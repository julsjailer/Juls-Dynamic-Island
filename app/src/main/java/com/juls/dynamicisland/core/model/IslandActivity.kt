package com.juls.dynamicisland.core.model

/**
 * Describes the activity currently represented by the island.
 *
 * This is UI/domain state only. System integrations must provide verified
 * data before an activity is shown as active.
 */
enum class IslandActivityType {
    IDLE,
    MEDIA,
    NOTIFICATION,
    TIMER,
    ALARM,
    CALL,
    DOWNLOAD,
    NAVIGATION,
    DEVICE
}

data class IslandActivity(
    val type: IslandActivityType = IslandActivityType.IDLE,
    val title: String,
    val subtitle: String? = null,
    val isOngoing: Boolean = false,
    val progress: Float? = null
) {
    init {
        require(progress == null || progress in 0f..1f) {
            "progress must be between 0 and 1"
        }
    }
}
