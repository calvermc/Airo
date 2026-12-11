package com.airo.app

import android.content.Context
import android.content.Intent

object AppLauncher {

    fun findPackage(context: Context, name: String): String? {
        val pm = context.packageManager
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        val labeled = pm.queryIntentActivities(intent, 0)
            .map { it.loadLabel(pm).toString() to it.activityInfo.packageName }
        val query = name.lowercase().trim()

        return labeled.firstOrNull { it.first.lowercase() == query }?.second
            ?: labeled.firstOrNull { it.first.lowercase().contains(query) }?.second
    }

    fun open(context: Context, packageName: String): Boolean {
        val launch = context.packageManager.getLaunchIntentForPackage(packageName) ?: return false
        launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(launch)
        return true
    }
}
