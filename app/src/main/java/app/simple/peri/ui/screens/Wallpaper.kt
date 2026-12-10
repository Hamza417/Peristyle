package app.simple.peri.ui.screens

import android.content.Context
import android.graphics.Bitmap
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Label
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.ColorMatrixColorFilter
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import app.simple.peri.R
import app.simple.peri.constants.Misc
import app.simple.peri.factories.TagsViewModelFactory
import app.simple.peri.models.Effect
import app.simple.peri.models.WallhavenFilter
import app.simple.peri.models.WallhavenWallpaper
import app.simple.peri.models.Wallpaper
import app.simple.peri.preferences.MainComposePreferences
import app.simple.peri.services.LiveAutoWallpaperService
import app.simple.peri.ui.commons.FolderBrowser
import app.simple.peri.ui.commons.LaunchEffectActivity
import app.simple.peri.ui.dialogs.common.ImageInfoDialog
import app.simple.peri.ui.dialogs.common.PleaseWaitDialog
import app.simple.peri.ui.dialogs.wallpaper.EffectsDialog
import app.simple.peri.ui.dialogs.wallpaper.ScreenSelectionDialog
import app.simple.peri.ui.nav.Routes
import app.simple.peri.ui.theme.LocalBarsSize
import app.simple.peri.utils.BitmapUtils.applyEffects
import app.simple.peri.utils.BitmapUtils.multiplyMatrices
import app.simple.peri.utils.ConditionUtils.isNotNull
import app.simple.peri.utils.FileUtils.toFile
import app.simple.peri.utils.FileUtils.toSize
import app.simple.peri.viewmodels.StateViewModel
import app.simple.peri.viewmodels.TagsViewModel
import app.simple.peri.viewmodels.WallhavenViewModel
import app.simple.peri.viewmodels.WallpaperUsageViewModel
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions.withCrossFade
import com.bumptech.glide.request.target.Target
import dev.chrisbanes.haze.HazeDefaults
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import me.saket.telephoto.zoomable.glide.ZoomableGlideImage
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

@Composable
fun Wallpaper(navController: NavHostController, associatedWallpaper: Wallpaper? = null) {
    val context = LocalContext.current
    val savedStateHandle = navController.previousBackStackEntry?.savedStateHandle
    val stateViewModel: StateViewModel = viewModel()
    val wallpaperUsageViewModel: WallpaperUsageViewModel = viewModel()
    val wallhavenViewModel: WallhavenViewModel = hiltViewModel()

    val wallpaper: Any? by rememberSaveable(savedStateHandle) {
        if (stateViewModel.getWallpaper() == null) {
            try {
                mutableStateOf(savedStateHandle?.get<Wallpaper>(Routes.WALLPAPER_ARG)
                                   ?: associatedWallpaper)
            } catch (_: ClassCastException) {
                mutableStateOf(savedStateHandle?.get<WallhavenWallpaper>(Routes.WALLPAPER_ARG))
            }
        } else {
            mutableStateOf(stateViewModel.getWallpaper())
        }
    }

    stateViewModel.setWallpaper(wallpaper) // Manually save state?

    var showScreenSelectionDialog by remember { mutableStateOf(false) }
    var showDownloadFolderScreen by remember { mutableStateOf(false) }
    var launchedEffectDownloader by remember { mutableStateOf(false) }
    var path by remember { mutableStateOf("") }
    var bitmap by remember { mutableStateOf<Bitmap?>(null) }
    var blurValue by remember { stateViewModel::blurValue } // 0F..25F
    var brightnessValue by remember { stateViewModel::brightnessValue } // -255F..255F
    var contrastValue by remember { stateViewModel::contrastValue } // 0F..10F
    var saturationValue by remember { stateViewModel::saturationValue } // 0F..2F
    var hueValueRed by remember { stateViewModel::hueValueRed } // 0F..360F
    var hueValueGreen by remember { stateViewModel::hueValueGreen } // 0F..360F
    var hueValueBlue by remember { stateViewModel::hueValueBlue } // 0F..360F
    var scaleValueRed by remember { stateViewModel::scaleValueRed } // 0F..1F
    var scaleValueGreen by remember { stateViewModel::scaleValueGreen } // 0F..1F
    var scaleValueBlue by remember { stateViewModel::scaleValueBlue } // 0F..1F
    var flipHorizontal by remember { stateViewModel::flipHorizontal }
    var flipVertical by remember { stateViewModel::flipVertical }
    var tags by remember { mutableStateOf(emptyList<String>()) }
    val wallhavenTags = wallhavenViewModel.tags.collectAsState().value
    val setTimes = wallpaperUsageViewModel.dataFlow.collectAsState().value.find {
        it.wallpaperId == if (wallpaper is Wallpaper) {
            (wallpaper as Wallpaper).id
        } else {
            (wallpaper as WallhavenWallpaper).id
        }
    }
    val coroutineScope = rememberCoroutineScope()
    val graphicsLayer = rememberGraphicsLayer()
    val tagsViewModel: TagsViewModel = viewModel(
            factory = TagsViewModelFactory(if (wallpaper is Wallpaper) {
                (wallpaper as Wallpaper).id
            } else {
                0
            }, "")
    )
    val showEditDialog = remember { mutableStateOf(false) }
    val showDetailsCard = remember { mutableStateOf(true) }
    val launchEffectActivity = remember { mutableStateOf(false) }
    val showWallpaperInfo = remember { mutableStateOf(false) }

    if (wallpaper is WallhavenWallpaper && (wallpaper as WallhavenWallpaper).id.isNotEmpty()) {
        LaunchedEffect((wallpaper as WallhavenWallpaper).id) {
            wallhavenViewModel.fetchWallpaperTags((wallpaper as WallhavenWallpaper).id)
        }
    }

    if (showEditDialog.value) {
        EffectsDialog(
                setShowDialog = {
                    showEditDialog.value = it
                    showDetailsCard.value = !it
                },
                initialBlurValue = blurValue,
                initialBrightnessValue = brightnessValue,
                initialContrastValue = contrastValue,
                initialSaturationValue = saturationValue,
                initialHueRedValue = hueValueRed,
                initialHueGreenValue = hueValueGreen,
                initialHueBlueValue = hueValueBlue,
                initialScaleRedValue = scaleValueRed,
                initialScaleGreenValue = scaleValueGreen,
                initialScaleBlueValue = scaleValueBlue,
                initialFlipHorizontal = flipHorizontal,
                initialFlipVertical = flipVertical,
                onApplyEffects = { blur, brightness, contrast, saturation, hueRed, hueGreen, hueBlue, scaleRed, scaleGreen, scaleBlue, flipHoriz, flipVert ->
                    blurValue = blur
                    brightnessValue = brightness
                    contrastValue = contrast
                    saturationValue = saturation
                    hueValueRed = hueRed
                    hueValueGreen = hueGreen
                    hueValueBlue = hueBlue
                    scaleValueRed = scaleRed
                    scaleValueGreen = scaleGreen
                    scaleValueBlue = scaleBlue
                    flipHorizontal = flipHoriz
                    flipVertical = flipVert
                },
                onSaveEffects = { blur, brightness, contrast, saturation, hueRed, hueGreen, hueBlue, scaleRed, scaleGreen, scaleBlue ->
                    stateViewModel.saveEffectInDatabase(
                            Effect(blur, brightness, contrast, saturation, hueRed, hueGreen, hueBlue, scaleRed, scaleGreen, scaleBlue)) {
                        Log.i("Wallpaper", "Effect saved")
                    }
                }
        )
    }

    if (showDownloadFolderScreen) {
        FolderBrowser(
                onStorageGranted = { s ->
                    path = s
                    showDownloadFolderScreen = false
                    launchedEffectDownloader = true

                },
                onCancel = {
                    showDownloadFolderScreen = false
                }
        )
    }

    if (showWallpaperInfo.value) {
        val mappedWallpaper: Wallpaper = remember(wallpaper) {
            when (val localWallpaper = wallpaper) {
                is Wallpaper -> localWallpaper
                is WallhavenWallpaper -> {
                    Wallpaper().apply {
                        name = "wallhaven-${localWallpaper.id}"
                        uri = localWallpaper.path
                        filePath = localWallpaper.path
                        width = localWallpaper.resolution?.split("x")?.getOrNull(0)?.toIntOrNull()
                        height = localWallpaper.resolution?.split("x")?.getOrNull(1)?.toIntOrNull()
                        size = localWallpaper.fileSize
                        prominentColor = try {
                            android.graphics.Color.parseColor(localWallpaper.colors?.getOrNull(0) ?: "#00000000")
                        } catch (_: Exception) {
                            android.graphics.Color.TRANSPARENT
                        }
                    }
                }
                else -> Wallpaper()
            }
        }

        ImageInfoDialog(
                wallpaper = mappedWallpaper,
                onDismiss = {
                    showWallpaperInfo.value = false
                }
        )
    }

    if (launchedEffectDownloader) {
        val url = (wallpaper as WallhavenWallpaper).path
        val fileName = "/wallhaven_${(wallpaper as WallhavenWallpaper).id}.jpg"

        PleaseWaitDialog(stateText = stringResource(R.string.downloading)) {
            /* no-op */
        }

        LaunchedEffect(url) {
            getCachedOrDownloadWallpaper(context, url, path + fileName)
            launchedEffectDownloader = false
        }
    }

    if (launchEffectActivity.value) {
        when {
            wallpaper.isNotNull() && wallpaper is Wallpaper -> {
                LaunchEffectActivity(
                        wallpaper = wallpaper as Wallpaper,
                        onEffect = { effect ->
                            blurValue = effect.blurValue
                            brightnessValue = effect.brightnessValue
                            contrastValue = effect.contrastValue
                            saturationValue = effect.saturationValue
                            hueValueRed = effect.hueRedValue
                            hueValueGreen = effect.hueGreenValue
                            hueValueBlue = effect.hueBlueValue
                            scaleValueRed = effect.scaleRedValue
                            scaleValueGreen = effect.scaleGreenValue
                            scaleValueBlue = effect.scaleBlueValue
                            Log.i("Wallpaper", "Effect launched: $effect")
                            launchEffectActivity.value = false
                        },
                        onCanceled = {
                            launchEffectActivity.value = false
                        })
            }
            wallpaper.isNotNull() && wallpaper is WallhavenWallpaper -> {
                val url = (wallpaper as WallhavenWallpaper).originalUrl
                val fileName = "/thumb_wallhaven_${(wallpaper as WallhavenWallpaper).id}.jpg"
                var loadedWallpaper by remember { mutableStateOf<Wallpaper?>(null) }

                LaunchedEffect(url) {
                    val file = getCachedOrDownloadWallpaper(context, url, context.cacheDir.absolutePath + fileName)
                    if (file != null) {
                        loadedWallpaper = Wallpaper.createFromFile(file, context)
                    }
                }

                if (loadedWallpaper == null && !launchedEffectDownloader) {
                    PleaseWaitDialog(stateText = stringResource(R.string.downloading)) {
                        /* no-op */
                    }
                }

                if (loadedWallpaper != null) {
                    LaunchEffectActivity(
                            wallpaper = loadedWallpaper!!,
                            onEffect = { effect ->
                                blurValue = effect.blurValue
                                brightnessValue = effect.brightnessValue
                                contrastValue = effect.contrastValue
                                saturationValue = effect.saturationValue
                                hueValueRed = effect.hueRedValue
                                hueValueGreen = effect.hueGreenValue
                                hueValueBlue = effect.hueBlueValue
                                scaleValueRed = effect.scaleRedValue
                                scaleValueGreen = effect.scaleGreenValue
                                scaleValueBlue = effect.scaleBlueValue
                                Log.i("Wallpaper", "Effect launched: $effect")
                                launchEffectActivity.value = false
                            },
                            onCanceled = {
                                launchEffectActivity.value = false
                            }
                    )
                }
            }
        }
    }

    tagsViewModel.getWallpaperTags().observeAsState().value?.let {
        tags = it
    }

    Box(
            modifier = Modifier.fillMaxSize(),
    ) {
        val currentScale = remember {
            mutableStateOf(ContentScale.Crop)
        }

        val hazeState = remember { HazeState() }

        // Initialize the main color matrix
        val colorMatrix = ColorMatrix()

        // Create color matrices for each transformation
        val rotateRedMatrix = ColorMatrix().apply { setToRotateRed(hueValueRed) }
        val rotateGreenMatrix = ColorMatrix().apply { setToRotateGreen(hueValueGreen) }
        val rotateBlueMatrix = ColorMatrix().apply { setToRotateBlue(hueValueBlue) }
        val saturationMatrix = ColorMatrix().apply { setToSaturation(saturationValue) }
        val scaleMatrix = ColorMatrix().apply { setToScale(scaleValueRed, scaleValueGreen, scaleValueBlue, 1F) }
        val scale = contrastValue
        val translate = (-0.5f * scale + 0.5f + brightnessValue / 255f) * 255f
        val contrastMatrix = ColorMatrix(
                floatArrayOf(
                        scale, 0f, 0f, 0f, translate,
                        0f, scale, 0f, 0f, translate,
                        0f, 0f, scale, 0f, translate,
                        0f, 0f, 0f, 1f, 0f
                )
        )

        val combinedMatrix = FloatArray(20) // Array to hold the combined matrix
        val tempMatrix = FloatArray(20) // Temporary array for intermediate results

        // Multiply the red and green rotation matrices and store the result in tempMatrix
        multiplyMatrices(rotateRedMatrix.values, rotateGreenMatrix.values, tempMatrix)

        // Multiply the result with the blue rotation matrix and store in combinedMatrix
        multiplyMatrices(tempMatrix, rotateBlueMatrix.values, combinedMatrix)

        // Multiply the result with the saturation matrix and store in tempMatrix
        multiplyMatrices(combinedMatrix, saturationMatrix.values, tempMatrix)

        // Multiply the result with the scale matrix and store in combinedMatrix
        multiplyMatrices(tempMatrix, scaleMatrix.values, combinedMatrix)

        // Multiply the result with the contrast matrix and store in tempMatrix
        multiplyMatrices(combinedMatrix, contrastMatrix.values, tempMatrix)

        // Set the combined matrix to the main color matrix
        colorMatrix.set(ColorMatrix(tempMatrix))

        Box(
                modifier = Modifier
                    .fillMaxSize()
                    .hazeSource(state = hazeState)
                    .drawWithContent {
                        // call record to capture the content in the graphics layer
                        graphicsLayer.record {
                            // draw the contents of the composable into the graphics layer
                            this@drawWithContent.drawContent()
                        }
                        // draw the graphics layer on the visible canvas
                        drawLayer(graphicsLayer)
                    },
        ) {
            when (wallpaper) {
                is Wallpaper -> {
                    ZoomableGlideImage(
                            model = (wallpaper as Wallpaper).filePath.toFile(),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer(
                                        scaleX = if (flipHorizontal) -1f else 1f,
                                        scaleY = if (flipVertical) -1f else 1f
                                )
                                .blur(blurValue.dp),
                            alignment = Alignment.Center,
                            contentScale = currentScale.value,
                            colorFilter = ColorMatrixColorFilter(colorMatrix),
                            onClick = {
                                showDetailsCard.value = !showDetailsCard.value
                            },
                            onLongClick = {
                                showEditDialog.value = true
                                showDetailsCard.value = false
                            },
                    )
                    {
                        it.transition(withCrossFade())
                            .disallowHardwareConfig()
                            .fitCenter()
                    }
                }
                is WallhavenWallpaper -> {
                    ZoomableGlideImage(
                            model = (wallpaper as WallhavenWallpaper).path,
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer(
                                        scaleX = if (flipHorizontal) -1f else 1f,
                                        scaleY = if (flipVertical) -1f else 1f
                                )
                                .blur(blurValue.dp),
                            alignment = Alignment.Center,
                            contentScale = currentScale.value,
                            colorFilter = ColorMatrixColorFilter(colorMatrix),
                            onClick = {
                                showDetailsCard.value = !showDetailsCard.value
                            },
                            onLongClick = {
                                showEditDialog.value = true
                                showDetailsCard.value = false
                            },
                    )
                    {
                        it.transition(withCrossFade())
                            .disallowHardwareConfig()
                            .fitCenter()
                            .thumbnail(
                                    Glide.with(context)
                                        .load((wallpaper as WallhavenWallpaper).originalUrl)
                            )
                    }
                }
            }
        }

        if (showDetailsCard.value) {
            Card(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 16.dp,
                                 end = 16.dp,
                                 bottom = LocalBarsSize.current.navigationBarHeight + 16.dp)
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .clip(RoundedCornerShape(32.dp))
                        .hazeEffect(state = hazeState,
                                    style = HazeDefaults.style(backgroundColor = Color(0x50000000), blurRadius = 15.dp)
                        ),
                    shape = RoundedCornerShape(32.dp),
                    colors = CardDefaults.cardColors(
                            containerColor = Color.Transparent,
                    )
            ) {
                Text(
                        text = stateViewModel.getWallpaperName() ?: "",
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp),
                        fontSize = 20.sp
                )

                Text(
                        text = buildString {
                            append(stateViewModel.getWallpaperWidth() ?: 0)
                            append(" x ")
                            append(stateViewModel.getWallpaperHeight() ?: 0)
                            append(", ")
                            append(stateViewModel.getWallpaperSize()?.toSize() ?: "")
                            append(", ")
                            when (wallpaper) {
                                is Wallpaper -> {
                                    append(stringResource(R.string.times, setTimes?.usageCount ?: 0))
                                }
                                is WallhavenWallpaper -> {
                                    append((wallpaper as WallhavenWallpaper).category)
                                    append(", ")
                                    append(stringResource(R.string.views, (wallpaper as WallhavenWallpaper).viewsCount))
                                }
                            }
                        },
                        fontWeight = FontWeight.Light,
                        color = Color.White,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp),
                        fontSize = 16.sp
                )

                if (tags.isNotEmpty() || wallhavenTags.isNotEmpty()) {
                    when (wallpaper) {
                        is Wallpaper -> {
                            Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Start,
                                    verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.Label,
                                        contentDescription = "",
                                        tint = Color.White,
                                        modifier = Modifier
                                            .width(32.dp)
                                            .height(32.dp)
                                            .padding(start = 12.dp, bottom = 16.dp)
                                )
                                Text(
                                        text = tags.joinToString(", "),
                                        fontWeight = FontWeight.Light,
                                        color = Color.White,
                                        modifier = Modifier.padding(start = 8.dp, bottom = 16.dp),
                                        fontSize = 18.sp
                                )
                            }
                        }
                        is WallhavenWallpaper -> {
                            Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Start,
                                    verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.Label,
                                        contentDescription = "",
                                        tint = Color.White,
                                        modifier = Modifier
                                            .width(32.dp)
                                            .height(32.dp)
                                            .padding(start = 16.dp, bottom = 8.dp)
                                )
                                LazyRow(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(start = 8.dp, bottom = 8.dp)
                                ) {
                                    item {
                                        AssistChip(
                                                onClick = {
                                                    val wallpaperId = (wallpaper as? WallhavenWallpaper)?.id ?: ""
                                                    val filter = navController.previousBackStackEntry?.savedStateHandle
                                                        ?.get<WallhavenFilter>(Routes.WALLHAVEN_FILTER)
                                                        ?.copy(query = "like:$wallpaperId")
                                                    navController.navigate(Routes.WALLHAVEN) {
                                                        navController.currentBackStackEntry?.savedStateHandle
                                                            ?.set(Routes.WALLHAVEN_ARG, filter)
                                                    }
                                                },
                                                label = { Text("like:${(wallpaper as WallhavenWallpaper).id}") },
                                                modifier = Modifier.padding(end = 8.dp),
                                                colors = AssistChipDefaults.assistChipColors(
                                                        containerColor = Color.White.copy(alpha = 0.15f),
                                                        labelColor = Color.White
                                                )
                                        )
                                    }
                                    items(wallhavenTags.size) { position ->
                                        AssistChip(
                                                onClick = {
                                                    val filter = navController.previousBackStackEntry?.savedStateHandle?.get<WallhavenFilter>(Routes.WALLHAVEN_FILTER)?.copy(
                                                            query = "id:" + wallhavenTags[position].id.toString()
                                                    )
                                                    navController.navigate(Routes.WALLHAVEN) {
                                                        navController.currentBackStackEntry?.savedStateHandle?.set(Routes.WALLHAVEN_ARG, filter)
                                                    }
                                                },
                                                label = {
                                                    Text(wallhavenTags[position].name)
                                                },
                                                modifier = Modifier.padding(
                                                        end = if (position == wallhavenTags.size - 1) 16.dp else 8.dp
                                                ),
                                                colors = AssistChipDefaults.assistChipColors(
                                                        containerColor = Color.White.copy(alpha = 0.15f),
                                                        labelColor = Color.White
                                                )
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Spacer(modifier = Modifier.height(8.dp))
                }

                val showWallpaperLaunchedEffect = remember { mutableStateOf(false) }

                if (showWallpaperLaunchedEffect.value) {
                    LaunchedEffect(showWallpaperLaunchedEffect) {
                        coroutineScope.launch {
                            bitmap = graphicsLayer.toImageBitmap().asAndroidBitmap()
                                .copy(MainComposePreferences.getWallpaperColorSpace(), true)
                                .applyEffects(blur = blurValue.times(Misc.BLUR_TIMES))

                            showScreenSelectionDialog = true
                            showWallpaperLaunchedEffect.value = false

                            try {
                                context.stopService(LiveAutoWallpaperService.getIntent(context))
                            } catch (_: IllegalStateException) {
                                Log.e("Wallpaper", "Service not running")
                            }
                        }
                    }
                }

                Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 12.dp, end = 12.dp, bottom = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                ) {
                    val listState = rememberLazyListState()
                    val showStartFade by remember {
                        derivedStateOf {
                            val info = listState.layoutInfo
                            val first = info.visibleItemsInfo.firstOrNull()
                            first != null && (first.index > 0 || first.offset < info.viewportStartOffset)
                        }
                    }
                    val showEndFade by remember {
                        derivedStateOf {
                            val info = listState.layoutInfo
                            val last = info.visibleItemsInfo.lastOrNull()
                            val total = info.totalItemsCount
                            !(last == null || total == 0) && if (last.index < total - 1) {
                                true
                            } else {
                                val itemEnd = last.offset + last.size
                                itemEnd > info.viewportEndOffset
                            }
                        }
                    }

                    val fadingEdgeWidth = 24.dp

                    LazyRow(
                            state = listState,
                            modifier = Modifier
                                .weight(1f)
                                .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }
                                .drawWithContent {
                                    drawContent()
                                    val w = size.width
                                    if (w > 0f) {
                                        val startFrac = if (showStartFade) (fadingEdgeWidth.toPx() / w).coerceIn(0f, 0.5f) else 0f
                                        val endFrac = if (showEndFade) (fadingEdgeWidth.toPx() / w).coerceIn(0f, 0.5f) else 0f
                                        if (startFrac > 0f || endFrac > 0f) {
                                            drawRect(
                                                    brush = Brush.horizontalGradient(
                                                            0f to Color.Transparent,
                                                            startFrac to Color.Black,
                                                            (1f - endFrac) to Color.Black,
                                                            1f to Color.Transparent
                                                    ),
                                                    blendMode = BlendMode.DstIn
                                            )
                                        }
                                    }
                                },
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (wallpaper is WallhavenWallpaper) {
                            item {
                                Button(
                                        onClick = {
                                            showDownloadFolderScreen = true
                                        },
                                        shape = RoundedCornerShape(50),
                                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.25f), contentColor = Color.White),
                                        modifier = Modifier.height(34.dp)
                                ) {
                                    Icon(
                                            imageVector = Icons.Rounded.Download,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(text = stringResource(R.string.save), fontSize = 14.sp, color = Color.White)
                                }
                            }
                        }

                        item {
                            Button(
                                    onClick = {
                                        showEditDialog.value = true
                                        showDetailsCard.value = false
                                    },
                                    shape = RoundedCornerShape(50),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.15f), contentColor = Color.White),
                                    modifier = Modifier.height(34.dp)
                            ) {
                                Icon(
                                        imageVector = Icons.Rounded.Edit,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = stringResource(R.string.edit), fontSize = 14.sp, color = Color.White)
                            }
                        }

                        item {
                            Button(
                                    onClick = {
                                        launchEffectActivity.value = true
                                    },
                                    shape = RoundedCornerShape(50),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.15f), contentColor = Color.White),
                                    modifier = Modifier.height(34.dp)
                            ) {
                                Icon(
                                        imageVector = Icons.Rounded.Bookmarks,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = stringResource(R.string.saved_effects), fontSize = 14.sp, color = Color.White)
                            }
                        }

                        item {
                            Button(
                                    onClick = {
                                        showWallpaperInfo.value = true
                                    },
                                    shape = RoundedCornerShape(50),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.15f), contentColor = Color.White),
                                    modifier = Modifier.height(34.dp)
                            ) {
                                Icon(
                                        imageVector = Icons.Rounded.Info,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = stringResource(R.string.information), fontSize = 14.sp, color = Color.White)
                            }
                        }
                    }

                    Button(
                            onClick = {
                                showWallpaperLaunchedEffect.value = true
                            },
                            shape = RoundedCornerShape(50),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.25f), contentColor = Color.White),
                            modifier = Modifier.height(34.dp)
                    ) {
                        Text(text = stringResource(R.string.set_as_wallpaper), fontSize = 14.sp, color = Color.White)
                    }
                }
            }
        }

        if (showScreenSelectionDialog) {
            val effect = Effect(
                    /* blurValue = */ blurValue,
                    /* brightnessValue = */ brightnessValue,
                    /* contrastValue = */ contrastValue,
                    /* saturationValue = */ saturationValue,
                    /* hueRedValue = */ hueValueRed,
                    /* hueGreenValue = */ hueValueGreen,
                    /* hueBlueValue = */ hueValueBlue,
                    /* scaleRedValue = */ scaleValueRed,
                    /* scaleGreenValue = */ scaleValueGreen,
                    /* scaleBlueValue = */ scaleValueBlue
            )

            when (wallpaper) {
                is Wallpaper -> {
                    ScreenSelectionDialog(
                            setShowDialog = { showScreenSelectionDialog = it },
                            context = context,
                            bitmap = bitmap!!,
                            effect = effect,
                            wallpaper = wallpaper as Wallpaper,
                            onSetWallpaper = {
                                wallpaperUsageViewModel.incrementUsageCount((wallpaper as Wallpaper))
                            }
                    )
                }
                is WallhavenWallpaper -> {
                    var downloadedWallpaper by remember { mutableStateOf<Wallpaper?>(null) }
                    var showPleaseWaitDialog by remember { mutableStateOf(false) }
                    val context = LocalContext.current
                    val url = (wallpaper as WallhavenWallpaper).path
                    val fileName = "/wallhaven_${(wallpaper as WallhavenWallpaper).id}.jpg"

                    LaunchedEffect(url) {
                        showPleaseWaitDialog = true
                        val file = getCachedOrDownloadWallpaper(context, url, context.cacheDir.absolutePath + fileName)
                        if (file != null) {
                            downloadedWallpaper = Wallpaper.createFromFile(file, context)
                        }

                        bitmap = graphicsLayer.toImageBitmap().asAndroidBitmap()
                            .copy(MainComposePreferences.getWallpaperColorSpace(), true)
                            .applyEffects(blur = blurValue.times(Misc.BLUR_TIMES))

                        showPleaseWaitDialog = false
                    }

                    if (showPleaseWaitDialog) {
                        PleaseWaitDialog(stateText = stringResource(R.string.downloading)) { /* no-op */ }
                    }

                    if (downloadedWallpaper != null) {
                        ScreenSelectionDialog(
                                setShowDialog = { showScreenSelectionDialog = it },
                                context = context,
                                bitmap = bitmap!!,
                                effect = effect,
                                wallpaper = downloadedWallpaper!!,
                                onSetWallpaper = {
                                    /* no-op */
                                }
                        )
                    }
                }
            }
        }
    }
}

suspend fun getCachedOrDownloadWallpaper(context: Context, imageUrl: String, absolutePath: String): File? = withContext(Dispatchers.IO) {
    try {
        // Try to get the cached file from Glide
        val future = Glide.with(context)
            .downloadOnly()
            .load(imageUrl)
            .submit(Target.SIZE_ORIGINAL, Target.SIZE_ORIGINAL)
        val cachedFile = future.get() // This is blocking, so it's safe in Dispatchers.IO

        if (cachedFile != null && cachedFile.exists()) {
            val destFile = File(absolutePath)
            if (cachedFile.absolutePath != destFile.absolutePath) {
                destFile.parentFile?.let { if (!it.exists()) it.mkdirs() }
                cachedFile.copyTo(destFile, overwrite = true)
            }
            return@withContext destFile
        }
    } catch (_: Exception) {
        // Ignore and fallback to download
    }

    // If not cached, download the wallpaper
    downloadWallpaper(imageUrl, absolutePath)
}

suspend fun downloadWallpaper(imageUrl: String, absolutePath: String): File? = withContext(Dispatchers.IO) {
    var connection: HttpURLConnection? = null
    try {
        val url = URL(imageUrl)
        connection = (url.openConnection() as HttpURLConnection).apply {
            connectTimeout = 10000
            readTimeout = 15000
            instanceFollowRedirects = true
            requestMethod = "GET"
            connect()
        }

        // Handle HTTP redirects manually if needed
        if (connection.responseCode in 300..399) {
            val newUrl = connection.getHeaderField("Location")
            connection.disconnect()
            return@withContext downloadWallpaper(newUrl, absolutePath)
        }

        if (connection.responseCode != HttpURLConnection.HTTP_OK) {
            Log.e("Download", "Server returned HTTP ${connection.responseCode}")
            return@withContext null
        }

        val file = File(absolutePath)
        file.parentFile?.let { if (!it.exists()) it.mkdirs() }
        if (file.exists()) {
            Log.w("Download", "File already exists: ${file.absolutePath}")
            return@withContext file
        }

        FileOutputStream(file).use { output ->
            connection.inputStream.use { input ->
                input.copyTo(output)
            }
        }

        Log.d("Download", "Downloaded to ${file.absolutePath}")
        file
    } catch (e: Exception) {
        Log.e("Download", "Error: ${e.message}", e)
        null
    } finally {
        connection?.disconnect()
    }
}
