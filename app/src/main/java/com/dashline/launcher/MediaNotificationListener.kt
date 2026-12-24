// Copyright (C) 2026 Metehan Kaygısız
// SPDX-License-Identifier: GPL-3.0-only

package com.dashline.launcher

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

/**
 * Empty notification listener. We don't handle notifications — its only purpose is
 * to let the user grant "Notification access", which is what unlocks
 * MediaSessionManager.getActiveSessions() so we can read the now-playing media.
 *
 * The two empty callbacks are required: both are abstract before Android 5.0, so
 * without them every notification on KitKat hits a method that doesn't exist.
 */
class MediaNotificationListener : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification?) = Unit
    override fun onNotificationRemoved(sbn: StatusBarNotification?) = Unit
}
