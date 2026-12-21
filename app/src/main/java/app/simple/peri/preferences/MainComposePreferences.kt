package app.simple.peri.preferences

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.os.Build
import android.util.Log
import app.simple.peri.models.Effect
import app.simple.peri.preferences.SharedPreferences.getSharedPreferences

@SuppressLint("UseKtx")
object MainComposePreferences {

    private const val GRID_SPAN_COUNT_VERT = "grid_span_count"
    private const val GRID_SPAN_COUNT_LAND = "grid_span_count_land"
    private const val WARNING_INDICATOR = "warning_indicator"
    private const val IMAGE_SHADOW = "image_shadow"
    private const val WALLPAPER_PICK_PRIORITY = "wallpaper_pick_priority"
    private const val IS_LOCK_SOURCE_SET = "is_lock_source_set"
    private const val IS_HOME_SOURCE_SET = "is_home_source_set"
    const val LOCK_TAG_ID = "lock_tag_id"
    const val LOCK_FOLDER_ID = "lock_folder_id__"
    private const val LOCK_FOLDER_NAME = "lock_folder_name__"
    const val HOME_TAG_ID = "home_tag_id"
    const val HOME_FOLDER_ID = "home_folder_id__"
    private const val HOME_FOLDER_NAME = "home_folder_name__"
    private const val LAST_LOCK_WALLPAPER_POSITION = "last_lock_wallpaper_position"
    private const val LAST_HOME_WALLPAPER_POSITION = "last_home_wallpaper_position"
    private const val AUTO_WALLPAPER_BLUR = "auto_wallpaper_blur"
    private const val AUTO_WALLPAPER_BRIGHTNESS = "auto_wallpaper_brightness"
    private const val AUTO_WALLPAPER_CONTRAST = "auto_wallpaper_contrast"
    private const val AUTO_WALLPAPER_SATURATION = "auto_wallpaper_saturation"
    private const val AUTO_WALLPAPER_HUE_RED = "auto_wallpaper_hue_red"
    private const val AUTO_WALLPAPER_HUE_GREEN = "auto_wallpaper_hue_green"
    private const val AUTO_WALLPAPER_HUE_BLUE = "auto_wallpaper_hue_blue"
    private const val AUTO_WALLPAPER_SCALE_RED = "auto_wallpaper_scale_red"
    private const val AUTO_WALLPAPER_SCALE_GREEN = "auto_wallpaper_scale_green"
    private const val AUTO_WALLPAPER_SCALE_BLUE = "auto_wallpaper_scale_blue"
    private const val AUTO_WALLPAPER_HOME_BLUR = "auto_wallpaper_home_blur"
    private const val AUTO_WALLPAPER_HOME_BRIGHTNESS = "auto_wallpaper_home_brightness"
    private const val AUTO_WALLPAPER_HOME_CONTRAST = "auto_wallpaper_home_contrast"
    private const val AUTO_WALLPAPER_HOME_SATURATION = "auto_wallpaper_home_saturation"
    private const val AUTO_WALLPAPER_HOME_HUE_RED = "auto_wallpaper_home_hue_red"
    private const val AUTO_WALLPAPER_HOME_HUE_GREEN = "auto_wallpaper_home_hue_green"
    private const val AUTO_WALLPAPER_HOME_HUE_BLUE = "auto_wallpaper_home_hue_blue"
    private const val AUTO_WALLPAPER_HOME_SCALE_RED = "auto_wallpaper_scale_red"
    private const val AUTO_WALLPAPER_HOME_SCALE_GREEN = "auto_wallpaper_scale_green"
    private const val AUTO_WALLPAPER_HOME_SCALE_BLUE = "auto_wallpaper_scale_blue"
    private const val AUTO_WALLPAPER_LOCK_BLUR = "auto_wallpaper_lock_blur"
    private const val AUTO_WALLPAPER_LOCK_BRIGHTNESS = "auto_wallpaper_lock_brightness"
    private const val AUTO_WALLPAPER_LOCK_CONTRAST = "auto_wallpaper_lock_contrast"
    private const val AUTO_WALLPAPER_LOCK_SATURATION = "auto_wallpaper_lock_saturation"
    private const val AUTO_WALLPAPER_LOCK_HUE_RED = "auto_wallpaper_lock_hue_red"
    private const val AUTO_WALLPAPER_LOCK_HUE_GREEN = "auto_wallpaper_lock_hue_green"
    private const val AUTO_WALLPAPER_LOCK_HUE_BLUE = "auto_wallpaper_lock_hue_blue"
    private const val AUTO_WALLPAPER_LOCK_SCALE_RED = "auto_wallpaper_lock_scale_red"
    private const val AUTO_WALLPAPER_LOCK_SCALE_GREEN = "auto_wallpaper_lock_scale_green"
    private const val AUTO_WALLPAPER_LOCK_SCALE_BLUE = "auto_wallpaper_lock_scale_blue"
    private const val DEVICE_WIDTH = "device_width"
    private const val DEVICE_HEIGHT = "device_height"
    private const val BOTTOM_HEADER = "bottom_header"
    private const val ORIGINAL_ASPECT_RATIO = "original_aspect_ratio"
    private const val AUTO_WALLPAPER_NOTIFICATION = "auto_wallpaper_notification"
    private const val ALL_WALLPAPER_PATHS = "all_wallpaper_paths"
    private const val SEMAPHORE_COUNT = "semaphore_count"
    private const val WALLPAPER_DETAILS = "wallpaper_details"
    private const val CHANGE_WHEN_ON = "change_when_on"
    private const val CHANGE_WHEN_OFF = "change_when_off"
    const val LAST_LIVE_WALLPAPER_PATH = "last_live_wallpaper_path"
    private const val SHOW_LOCK_SCREEN_WALLPAPER = "show_lock_screen_wallpaper"
    private const val DONT_CHANGE_WHEN_LANDSCAPE = "dont_change_when_landscape"
    private const val DONT_CHANGE_WHEN_PORTRAIT = "dont_change_when_portrait"
    private const val DONT_CHANGE_WHEN_LOW_BATTERY = "dont_change_when_low_battery"
    private const val DONT_CHANGE_WHEN_SCREEN_OFF = "dont_change_when_screen_off"
    private const val DOUBLE_TAP_TO_CHANGE = "double_tap_to_change"
    private const val TWO_FINGER_SWIPE_UP_TO_CHANGE = "two_finger_swipe_up_to_change"
    private const val THREE_FINGER_SWIPE_UP_TO_CHANGE = "three_finger_swipe_up_to_change"
    private const val MAX_SET_COUNT = "max_set_count"
    private const val WALLPAPER_SET_METHOD = "wallpaper_set_method"
    private const val WALLPAPER_COLOR_SPACE = "wallpaper_color_space"
    private const val MARGIN_BETWEEN = "margin_between_wallpapers"
    private const val SKIP_PALETTE = "skip_palette"
    private const val SAVED_DEVICE_RESOLUTION = "device_resolution"
    private const val WALLPAPER_CROP_MODE = "wallpaper_crop_mode"
    private const val NOTIFICATION_DELETE_BUTTON = "notification_delete_button"
    private const val PROMINENT_COLOR_DOT = "prominent_color_dot"

    const val DISABLE_ANIMATIONS = "disable_animations"
    const val PREDICTIVE_BACK = "predictive_back"
    const val HOME_INTERFACE = "home_interface"
    const val LIVE_WALLPAPER_TRANSITION_EFFECT = "transition_effect"

    // ----------------------------------------------------------------------------------------------------- //

    const val HOME_INTERFACE_PERISTYLE = 0
    const val HOME_INTERFACE_IMMERSIVE = 1

    const val PRIORITY_DEFAULT = 0
    const val PRIORITY_NEW_FIRST = 1
    const val PRIORITY_OLD_FIRST = 2

    fun getWallpaperPickPriority(): Int {
        return getSharedPreferences().getInt(WALLPAPER_PICK_PRIORITY, PRIORITY_DEFAULT)
    }

    fun setWallpaperPickPriority(priority: Int) {
        getSharedPreferences().edit().putInt(WALLPAPER_PICK_PRIORITY, priority).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getGridSpanCountPortrait(): Int {
        return getSharedPreferences().getInt(GRID_SPAN_COUNT_VERT, 2)
    }

    fun setGridSpanCountPortrait(value: Int) {
        getSharedPreferences().edit().putInt(GRID_SPAN_COUNT_VERT, value).apply()
    }

    fun getGridSpanCountLandscape(): Int {
        return getSharedPreferences().getInt(GRID_SPAN_COUNT_LAND, 3)
    }

    fun setGridSpanCountLandscape(value: Int) {
        getSharedPreferences().edit().putInt(GRID_SPAN_COUNT_LAND, value).apply()
    }

    fun getGridSpanCount(isLandscape: Boolean): Int {
        return if (isLandscape) {
            getGridSpanCountLandscape()
        } else {
            getGridSpanCountPortrait()
        }
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getLiveWallpaperTransitionEffect(): Int {
        return getSharedPreferences().getInt(LIVE_WALLPAPER_TRANSITION_EFFECT, app.simple.peri.services.LiveAutoWallpaperService.TRANSITION_CROSSFADE)
    }

    fun setLiveWallpaperTransitionEffect(value: Int) {
        getSharedPreferences().edit().putInt(LIVE_WALLPAPER_TRANSITION_EFFECT, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getShowWarningIndicator(): Boolean {
        return getSharedPreferences().getBoolean(WARNING_INDICATOR, false)
    }

    fun setShowWarningIndicator(value: Boolean) {
        getSharedPreferences().edit().putBoolean(WARNING_INDICATOR, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getShowImageShadow(): Boolean {
        return getSharedPreferences().getBoolean(IMAGE_SHADOW, false)
    }

    fun setShowImageShadow(value: Boolean) {
        getSharedPreferences().edit().putBoolean(IMAGE_SHADOW, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getShowProminentColorDot(): Boolean {
        return getSharedPreferences().getBoolean(PROMINENT_COLOR_DOT, false)
    }

    fun setShowProminentColorDot(value: Boolean) {
        getSharedPreferences().edit().putBoolean(PROMINENT_COLOR_DOT, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun isLockSourceSet(): Boolean {
        return getSharedPreferences().getBoolean(IS_LOCK_SOURCE_SET, false)
    }

    fun setIsLockSourceSet(value: Boolean) {
        getSharedPreferences().edit().putBoolean(IS_LOCK_SOURCE_SET, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun isHomeSourceSet(): Boolean {
        return getSharedPreferences().getBoolean(IS_HOME_SOURCE_SET, false)
    }

    fun setIsHomeSourceSet(value: Boolean) {
        getSharedPreferences().edit().putBoolean(IS_HOME_SOURCE_SET, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getLockTagId(): String? {
        return if (isLockSourceSet()) {
            getSharedPreferences().getString(LOCK_TAG_ID, null)
        } else {
            null
        }
    }

    fun setLockTagId(value: String?) {
        getSharedPreferences().edit().putString(LOCK_TAG_ID, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getLockFolderId(): Int {
        return if (isLockSourceSet()) {
            getSharedPreferences().getInt(LOCK_FOLDER_ID, -1)
        } else {
            -1
        }
    }

    fun setLockFolderId(value: Int) {
        getSharedPreferences().edit().putInt(LOCK_FOLDER_ID, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getLockFolderName(): String? {
        return getSharedPreferences().getString(LOCK_FOLDER_NAME, null)
    }

    fun setLockFolderName(value: String?) {
        getSharedPreferences().edit().putString(LOCK_FOLDER_NAME, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getHomeTagId(): String? {
        return if (isHomeSourceSet()) {
            getSharedPreferences().getString(HOME_TAG_ID, null)
        } else {
            null
        }
    }

    fun setHomeTagId(value: String?) {
        getSharedPreferences().edit().putString(HOME_TAG_ID, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getHomeFolderId(): Int {
        return if (isHomeSourceSet()) {
            getSharedPreferences().getInt(HOME_FOLDER_ID, -1)
        } else {
            -1
        }
    }

    fun setHomeFolderId(value: Int) {
        getSharedPreferences().edit().putInt(HOME_FOLDER_ID, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getHomeFolderName(): String? {
        return getSharedPreferences().getString(HOME_FOLDER_NAME, null)
    }

    fun setHomeFolderName(value: String?) {
        getSharedPreferences().edit().putString(HOME_FOLDER_NAME, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getLastLockWallpaperPosition(): Int {
        return getSharedPreferences().getInt(LAST_LOCK_WALLPAPER_POSITION, 0)
    }

    fun setLastLockWallpaperPosition(value: Int) {
        getSharedPreferences().edit().putInt(LAST_LOCK_WALLPAPER_POSITION, value).apply()
    }

    fun getLastHomeWallpaperPosition(): Int {
        return getSharedPreferences().getInt(LAST_HOME_WALLPAPER_POSITION, 0)
    }

    fun setLastHomeWallpaperPosition(value: Int): Boolean {
        return getSharedPreferences().edit().putInt(LAST_HOME_WALLPAPER_POSITION, value).commit()
    }

    fun resetLastHomeWallpaperPosition() {
        getSharedPreferences().edit().remove(LAST_HOME_WALLPAPER_POSITION).apply()
    }

    fun resetLastWallpaperPosition(isHome: Boolean) {
        if (isHome) {
            resetLastHomeWallpaperPosition()
        } else {
            resetLastLockWallpaperPosition()
        }
    }

    fun resetLastLockWallpaperPosition() {
        getSharedPreferences().edit().remove(LAST_LOCK_WALLPAPER_POSITION).apply()
    }

    fun setLastWallpaperPosition(isHome: Boolean, position: Int) {
        if (isHome) {
            setLastHomeWallpaperPosition(position)
        } else {
            setLastLockWallpaperPosition(position)
        }
    }

    fun resetLastWallpaperPositions() {
        getSharedPreferences().edit().remove(LAST_LOCK_WALLPAPER_POSITION).apply()
        getSharedPreferences().edit().remove(LAST_HOME_WALLPAPER_POSITION).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getAutoWallpaperBlur(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_BLUR, 0f)
    }

    fun setAutoWallpaperBlur(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_BLUR, value).apply()
    }

    fun getAutoWallpaperBrightness(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_BRIGHTNESS, 0f)
    }

    fun setAutoWallpaperBrightness(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_BRIGHTNESS, value).apply()
    }

    fun getAutoWallpaperContrast(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_CONTRAST, 1f)
    }

    fun setAutoWallpaperContrast(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_CONTRAST, value).apply()
    }

    fun getAutoWallpaperSaturation(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_SATURATION, 1f)
    }

    fun setAutoWallpaperSaturation(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_SATURATION, value).apply()
    }

    fun getAutoWallpaperHueRed(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HUE_RED, 0f)
    }

    fun setAutoWallpaperHueRed(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HUE_RED, value).apply()
    }

    fun getAutoWallpaperHueGreen(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HUE_GREEN, 0f)
    }

    fun setAutoWallpaperHueGreen(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HUE_GREEN, value).apply()
    }

    fun getAutoWallpaperHueBlue(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HUE_BLUE, 0f)
    }

    fun setAutoWallpaperHueBlue(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HUE_BLUE, value).apply()
    }

    fun getAutoWallpaperScaleRed(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_SCALE_RED, 1f)
    }

    fun setAutoWallpaperScaleRed(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_SCALE_RED, value).apply()
    }

    fun getAutoWallpaperScaleGreen(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_SCALE_GREEN, 1f)
    }

    fun setAutoWallpaperScaleGreen(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_SCALE_GREEN, value).apply()
    }

    fun getAutoWallpaperScaleBlue(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_SCALE_BLUE, 1f)
    }

    fun setAutoWallpaperScaleBlue(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_SCALE_BLUE, value).apply()
    }

    fun getWallpaperEffects(): Effect {
        return Effect(
                getAutoWallpaperBlur(),
                getAutoWallpaperBrightness(),
                getAutoWallpaperContrast(),
                getAutoWallpaperSaturation(),
                getAutoWallpaperHueRed(),
                getAutoWallpaperHueGreen(),
                getAutoWallpaperHueBlue(),
                getAutoWallpaperScaleRed(),
                getAutoWallpaperScaleGreen(),
                getAutoWallpaperScaleBlue()
        )
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getAutoWallpaperHomeBlur(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HOME_BLUR, 0f)
    }

    fun setAutoWallpaperHomeBlur(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HOME_BLUR, value).apply()
    }

    fun getAutoWallpaperHomeBrightness(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HOME_BRIGHTNESS, 0f)
    }

    fun setAutoWallpaperHomeBrightness(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HOME_BRIGHTNESS, value).apply()
    }

    fun getAutoWallpaperHomeContrast(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HOME_CONTRAST, 1f)
    }

    fun setAutoWallpaperHomeContrast(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HOME_CONTRAST, value).apply()
    }

    fun getAutoWallpaperHomeSaturation(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HOME_SATURATION, 1f)
    }

    fun setAutoWallpaperHomeSaturation(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HOME_SATURATION, value).apply()
    }

    fun getAutoWallpaperHomeHueRed(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HOME_HUE_RED, 0f)
    }

    fun setAutoWallpaperHomeHueRed(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HOME_HUE_RED, value).apply()
    }

    fun getAutoWallpaperHomeHueGreen(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HOME_HUE_GREEN, 0f)
    }

    fun setAutoWallpaperHomeHueGreen(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HOME_HUE_GREEN, value).apply()
    }

    fun getAutoWallpaperHomeHueBlue(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HOME_HUE_BLUE, 0f)
    }

    fun setAutoWallpaperHomeHueBlue(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HOME_HUE_BLUE, value).apply()
    }

    fun getAutoWallpaperHomeScaleRed(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HOME_SCALE_RED, 1f)
    }

    fun setAutoWallpaperHomeScaleRed(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HOME_SCALE_RED, value).apply()
    }

    fun getAutoWallpaperHomeScaleGreen(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HOME_SCALE_GREEN, 1f)
    }

    fun setAutoWallpaperHomeScaleGreen(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HOME_SCALE_GREEN, value).apply()
    }

    fun getAutoWallpaperHomeScaleBlue(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_HOME_SCALE_BLUE, 1f)
    }

    fun setAutoWallpaperHomeScaleBlue(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_HOME_SCALE_BLUE, value).apply()
    }

    fun getHomeScreenEffects(): Effect {
        if (isHomeSourceSet()) {
            return Effect(
                    getAutoWallpaperHomeBlur(),
                    getAutoWallpaperHomeBrightness(),
                    getAutoWallpaperHomeContrast(),
                    getAutoWallpaperHomeSaturation(),
                    getAutoWallpaperHomeHueRed(),
                    getAutoWallpaperHomeHueGreen(),
                    getAutoWallpaperHomeHueBlue(),
                    getAutoWallpaperHomeScaleRed(),
                    getAutoWallpaperHomeScaleGreen(),
                    getAutoWallpaperHomeScaleBlue()
            )
        } else {
            return getWallpaperEffects()
        }
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getAutoWallpaperLockBlur(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_LOCK_BLUR, 0f)
    }

    fun setAutoWallpaperLockBlur(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_LOCK_BLUR, value).apply()
    }

    fun getAutoWallpaperLockBrightness(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_LOCK_BRIGHTNESS, 0f)
    }

    fun setAutoWallpaperLockBrightness(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_LOCK_BRIGHTNESS, value).apply()
    }

    fun getAutoWallpaperLockContrast(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_LOCK_CONTRAST, 1f)
    }

    fun setAutoWallpaperLockContrast(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_LOCK_CONTRAST, value).apply()
    }

    fun getAutoWallpaperLockSaturation(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_LOCK_SATURATION, 1f)
    }

    fun setAutoWallpaperLockSaturation(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_LOCK_SATURATION, value).apply()
    }

    fun getAutoWallpaperLockHueRed(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_LOCK_HUE_RED, 0f)
    }

    fun setAutoWallpaperLockHueRed(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_LOCK_HUE_RED, value).apply()
    }

    fun getAutoWallpaperLockHueGreen(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_LOCK_HUE_GREEN, 0f)
    }

    fun setAutoWallpaperLockHueGreen(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_LOCK_HUE_GREEN, value).apply()
    }

    fun getAutoWallpaperLockHueBlue(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_LOCK_HUE_BLUE, 0f)
    }

    fun setAutoWallpaperLockHueBlue(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_LOCK_HUE_BLUE, value).apply()
    }

    fun getAutoWallpaperLockScaleRed(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_LOCK_SCALE_RED, 1f)
    }

    fun setAutoWallpaperLockScaleRed(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_LOCK_SCALE_RED, value).apply()
    }

    fun getAutoWallpaperLockScaleGreen(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_LOCK_SCALE_GREEN, 1f)
    }

    fun setAutoWallpaperLockScaleGreen(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_LOCK_SCALE_GREEN, value).apply()
    }

    fun getAutoWallpaperLockScaleBlue(): Float {
        return getSharedPreferences().getFloat(AUTO_WALLPAPER_LOCK_SCALE_BLUE, 1f)
    }

    fun setAutoWallpaperLockScaleBlue(value: Float) {
        getSharedPreferences().edit().putFloat(AUTO_WALLPAPER_LOCK_SCALE_BLUE, value).apply()
    }

    fun getLockScreenEffects(): Effect {
        if (isLockSourceSet()) {
            return Effect(
                    getAutoWallpaperLockBlur(),
                    getAutoWallpaperLockBrightness(),
                    getAutoWallpaperLockContrast(),
                    getAutoWallpaperLockSaturation(),
                    getAutoWallpaperLockHueRed(),
                    getAutoWallpaperLockHueGreen(),
                    getAutoWallpaperLockHueBlue(),
                    getAutoWallpaperLockScaleRed(),
                    getAutoWallpaperLockScaleGreen(),
                    getAutoWallpaperLockScaleBlue()
            )
        } else {
            return getWallpaperEffects()
        }
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun clearAutoWallpaperValues() {
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_BLUR).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_BRIGHTNESS).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_CONTRAST).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HOME_BLUR).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HOME_BRIGHTNESS).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HOME_CONTRAST).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_LOCK_BLUR).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_LOCK_BRIGHTNESS).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_LOCK_CONTRAST).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_SATURATION).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HUE_RED).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HUE_GREEN).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HUE_BLUE).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_SCALE_RED).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_SCALE_GREEN).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_SCALE_BLUE).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HOME_SATURATION).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HOME_HUE_RED).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HOME_HUE_GREEN).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HOME_HUE_BLUE).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HOME_SCALE_RED).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HOME_SCALE_GREEN).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_HOME_SCALE_BLUE).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_LOCK_SATURATION).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_LOCK_HUE_RED).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_LOCK_HUE_GREEN).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_LOCK_HUE_BLUE).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_LOCK_SCALE_RED).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_LOCK_SCALE_GREEN).apply()
        getSharedPreferences().edit().remove(AUTO_WALLPAPER_LOCK_SCALE_BLUE).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    private fun getDeviceWidth(): Int {
        return getSharedPreferences().getInt(DEVICE_WIDTH, 1080)
    }

    private fun setDeviceWidth(value: Int) {
        getSharedPreferences().edit().putInt(DEVICE_WIDTH, value).apply()
    }

    private fun getDeviceHeight(): Int {
        return getSharedPreferences().getInt(DEVICE_HEIGHT, 1920)
    }

    private fun setDeviceHeight(value: Int) {
        getSharedPreferences().edit().putInt(DEVICE_HEIGHT, value).apply()
    }

    fun setDeviceDimensions(width: Int, height: Int) {
        Log.i("MainComposePreferences", "Device dimensions: $width x $height")
        if (width > 0 && height > 0) {
            setDeviceWidth(width)
            setDeviceHeight(height)
        } else {
            Log.e("MainComposePreferences", "Invalid device dimensions: $width x $height")
        }
    }

    fun getAspectRatio(): Float {
        return getDeviceWidth().toFloat() / getDeviceHeight().toFloat()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getBottomHeader(): Boolean {
        return getSharedPreferences().getBoolean(BOTTOM_HEADER, false)
    }

    fun setBottomHeader(value: Boolean) {
        getSharedPreferences().edit().putBoolean(BOTTOM_HEADER, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun isOriginalAspectRatio(): Boolean {
        return getSharedPreferences().getBoolean(ORIGINAL_ASPECT_RATIO, false)
    }

    fun setOriginalAspectRatio(value: Boolean) {
        getSharedPreferences().edit().putBoolean(ORIGINAL_ASPECT_RATIO, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getAutoWallpaperNotification(): Boolean {
        return getSharedPreferences().getBoolean(AUTO_WALLPAPER_NOTIFICATION, true)
    }

    fun setAutoWallpaperNotification(value: Boolean) {
        getSharedPreferences().edit().putBoolean(AUTO_WALLPAPER_NOTIFICATION, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getAllowedPaths(): Set<String> {
        return getSharedPreferences().getStringSet(ALL_WALLPAPER_PATHS, setOf())!!
    }

    private fun setWallpapersPaths(value: Set<String>): Boolean {
        return getSharedPreferences().edit().putStringSet(ALL_WALLPAPER_PATHS, value).commit()
    }

    fun removeWallpaperPath(path: String) {
        val paths = getAllowedPaths().toMutableSet()
        paths.remove(path)
        setWallpapersPaths(paths)
    }

    fun clearWallpaperPaths() {
        getSharedPreferences().edit().remove(ALL_WALLPAPER_PATHS).apply()
    }

    fun addWallpaperPath(path: String) {
        val paths = getAllowedPaths().toMutableSet()
        paths.add(path)
        setWallpapersPaths(paths)
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getSemaphoreCount(): Int {
        return getSharedPreferences().getInt(SEMAPHORE_COUNT, 1)
            .coerceAtLeast(1)
            .coerceAtMost(20)
    }

    fun setSemaphoreCount(value: Int) {
        getSharedPreferences().edit().putInt(SEMAPHORE_COUNT, value
            .coerceAtLeast(1).coerceAtMost(20))
            .apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getMarginBetween(): Boolean {
        return getSharedPreferences().getBoolean(MARGIN_BETWEEN, true)
    }

    fun setMarginBetween(marginBetween: Boolean) {
        getSharedPreferences().edit().putBoolean(MARGIN_BETWEEN, marginBetween).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getWallpaperDetails(): Boolean {
        return getSharedPreferences().getBoolean(WALLPAPER_DETAILS, true)
    }

    fun setWallpaperDetails(value: Boolean) {
        getSharedPreferences().edit().putBoolean(WALLPAPER_DETAILS, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getChangeWhenOn(): Boolean {
        return getSharedPreferences().getBoolean(CHANGE_WHEN_ON, false)
    }

    fun setChangeWhenOn(value: Boolean) {
        getSharedPreferences().edit().putBoolean(CHANGE_WHEN_ON, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getChangeWhenOff(): Boolean {
        return getSharedPreferences().getBoolean(CHANGE_WHEN_OFF, false)
    }

    fun setChangeWhenOff(value: Boolean) {
        getSharedPreferences().edit().putBoolean(CHANGE_WHEN_OFF, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getShowLockScreenWallpaper(): Boolean {
        return getSharedPreferences().getBoolean(SHOW_LOCK_SCREEN_WALLPAPER, true)
    }

    fun setShowLockScreenWallpaper(value: Boolean) {
        getSharedPreferences().edit().putBoolean(SHOW_LOCK_SCREEN_WALLPAPER, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getLastLiveWallpaperPath(): String? {
        return getSharedPreferences().getString(LAST_LIVE_WALLPAPER_PATH, null)
    }

    fun setLastLiveWallpaperPath(value: String?) {
        getSharedPreferences().edit().putString(LAST_LIVE_WALLPAPER_PATH, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getDontChangeWhenLandscape(): Boolean {
        return getSharedPreferences().getBoolean(DONT_CHANGE_WHEN_LANDSCAPE, false)
    }

    fun setDontChangeWhenLandscape(value: Boolean) {
        getSharedPreferences().edit().putBoolean(DONT_CHANGE_WHEN_LANDSCAPE, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getDontChangeWhenPortrait(): Boolean {
        return getSharedPreferences().getBoolean(DONT_CHANGE_WHEN_PORTRAIT, false)
    }

    fun setDontChangeWhenPortrait(value: Boolean) {
        getSharedPreferences().edit().putBoolean(DONT_CHANGE_WHEN_PORTRAIT, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getDontChangeWhenLowBattery(): Boolean {
        return getSharedPreferences().getBoolean(DONT_CHANGE_WHEN_LOW_BATTERY, false)
    }

    fun setDontChangeWhenLowBattery(value: Boolean) {
        getSharedPreferences().edit().putBoolean(DONT_CHANGE_WHEN_LOW_BATTERY, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getDontChangeWhenScreenOff(): Boolean {
        return getSharedPreferences().getBoolean(DONT_CHANGE_WHEN_SCREEN_OFF, false)
    }

    fun setDontChangeWhenScreenOff(value: Boolean) {
        getSharedPreferences().edit().putBoolean(DONT_CHANGE_WHEN_SCREEN_OFF, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun isDoubleTapToChange(): Boolean {
        return getSharedPreferences().getBoolean(DOUBLE_TAP_TO_CHANGE, false)
    }

    fun isTwoFingerSwipeUpToChange(): Boolean {
        return getSharedPreferences().getBoolean(TWO_FINGER_SWIPE_UP_TO_CHANGE, false)
    }

    fun isThreeFingerSwipeUpToChange(): Boolean {
        return getSharedPreferences().getBoolean(THREE_FINGER_SWIPE_UP_TO_CHANGE, false)
    }

    fun setDoubleTapToChange(value: Boolean) {
        getSharedPreferences().edit().putBoolean(DOUBLE_TAP_TO_CHANGE, value).apply()
    }

    fun setTwoFingerSwipeUpToChange(value: Boolean) {
        getSharedPreferences().edit().putBoolean(TWO_FINGER_SWIPE_UP_TO_CHANGE, value).apply()
    }

    fun setThreeFingerSwipeUpToChange(value: Boolean) {
        getSharedPreferences().edit().putBoolean(THREE_FINGER_SWIPE_UP_TO_CHANGE, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getDisableAnimations(): Boolean {
        return getSharedPreferences().getBoolean(DISABLE_ANIMATIONS, false)
    }

    fun setDisableAnimations(value: Boolean) {
        getSharedPreferences().edit().putBoolean(DISABLE_ANIMATIONS, value).apply()
    }

    fun isPredictiveBack(): Boolean {
        return getSharedPreferences().getBoolean(PREDICTIVE_BACK, true)
    }

    fun setPredictiveBack(value: Boolean) {
        getSharedPreferences().edit().putBoolean(PREDICTIVE_BACK, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getMaxSetCount(): Int {
        return getSharedPreferences().getInt(MAX_SET_COUNT, 0)
    }

    fun setMaxSetCount(value: Int) {
        getSharedPreferences().edit().putInt(MAX_SET_COUNT, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    const val BITMAP = 0
    const val STREAM = 1

    fun getWallpaperSetMethod(): Int {
        return getSharedPreferences().getInt(WALLPAPER_SET_METHOD, BITMAP)
    }

    fun setWallpaperSetMethod(value: Int) {
        getSharedPreferences().edit().putInt(WALLPAPER_SET_METHOD, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getWallpaperColorSpace(): Bitmap.Config {
        return when (getSharedPreferences().getInt(WALLPAPER_COLOR_SPACE, 5)) {
            3 -> Bitmap.Config.RGB_565
            4 -> Bitmap.Config.ARGB_4444
            8 -> {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    Bitmap.Config.RGBA_1010102
                } else {
                    Bitmap.Config.ARGB_8888
                }
            }
            else -> Bitmap.Config.ARGB_8888
        }
    }

    fun setWallpaperColorSpace(value: Bitmap.Config) {
        val intValue = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when (value) {
                Bitmap.Config.RGB_565 -> 3
                Bitmap.Config.ARGB_8888 -> 5
                Bitmap.Config.RGBA_1010102 -> 8
                else -> 5 // Default to ARGB_8888
            }
        } else {
            when (value) {
                Bitmap.Config.RGB_565 -> 3
                Bitmap.Config.ARGB_8888 -> 5
                else -> 5 // Default to ARGB_8888
            }
        }

        getSharedPreferences().edit().putInt(WALLPAPER_COLOR_SPACE, intValue).apply()
    }

    fun skipPalette(): Boolean {
        return getSharedPreferences().getBoolean(SKIP_PALETTE, true)
    }

    fun setSkipPalette(value: Boolean) {
        getSharedPreferences().edit().putBoolean(SKIP_PALETTE, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    /**
     * Saved device resolution in format width,height
     */
    fun getSavedDeviceResolution(): Pair<Int, Int>? {
        val res = getSharedPreferences().getString(SAVED_DEVICE_RESOLUTION, null)
        return if (res != null) {
            val parts = res.split(",")
            if (parts.size == 2) {
                val width = parts[0].toIntOrNull() ?: 1080
                val height = parts[1].toIntOrNull() ?: 1920
                Pair(width, height)
            } else {
                null
            }
        } else {
            null
        }
    }

    fun setSavedDeviceResolution(width: Int, height: Int) {
        val res = "$width,$height"
        getSharedPreferences().edit().putString(SAVED_DEVICE_RESOLUTION, res).apply()
    }

    fun getSavedWidth(): Int? {
        return getSavedDeviceResolution()?.first
    }

    fun getSavedHeight(): Int? {
        return getSavedDeviceResolution()?.second
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getWallpaperCropMode(): Boolean {
        return getSharedPreferences().getBoolean(WALLPAPER_CROP_MODE, true)
    }

    fun setWallpaperCropMode(value: Boolean) {
        getSharedPreferences().edit().putBoolean(WALLPAPER_CROP_MODE, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun isNotificationDeleteButtonEnabled(): Boolean {
        return getSharedPreferences().getBoolean(NOTIFICATION_DELETE_BUTTON, true)
    }

    fun setNotificationDeleteButtonEnabled(value: Boolean) {
        getSharedPreferences().edit().putBoolean(NOTIFICATION_DELETE_BUTTON, value).apply()
    }

    // ----------------------------------------------------------------------------------------------------- //

    fun getHomeInterface(): Int {
        return getSharedPreferences().getInt(HOME_INTERFACE, HOME_INTERFACE_PERISTYLE)
    }

    fun setHomeInterface(value: Int) {
        getSharedPreferences().edit().putInt(HOME_INTERFACE, value).apply()
    }
}
