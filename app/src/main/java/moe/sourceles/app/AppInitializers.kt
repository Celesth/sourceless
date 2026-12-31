/*
 * Copyright (c) 2020 Hai Zhang <dreaming.in.code.zh@gmail.com>
 * All Rights Reserved.
 */

package moe.sourceles.app

import android.os.AsyncTask
import android.os.Build
import android.webkit.WebView
import jcifs.context.SingletonContext
import moe.sourceles.BuildConfig
import moe.sourceles.coil.initializeCoil
import moe.sourceles.filejob.fileJobNotificationTemplate
import moe.sourceles.ftpserver.ftpServerServiceNotificationTemplate
import moe.sourceles.hiddenapi.HiddenApi
import moe.sourceles.provider.FileSystemProviders
import moe.sourceles.settings.Settings
import moe.sourceles.storage.FtpServerAuthenticator
import moe.sourceles.storage.SftpServerAuthenticator
import moe.sourceles.storage.SmbServerAuthenticator
import moe.sourceles.storage.StorageVolumeListLiveData
import moe.sourceles.storage.WebDavServerAuthenticator
import moe.sourceles.theme.custom.CustomThemeHelper
import moe.sourceles.theme.night.NightModeHelper
import java.util.Properties
import moe.sourceles.provider.ftp.client.Client as FtpClient
import moe.sourceles.provider.sftp.client.Client as SftpClient
import moe.sourceles.provider.smb.client.Client as SmbClient
import moe.sourceles.provider.webdav.client.Client as WebDavClient

val appInitializers = listOf(
    ::initializeFirebase,
    ::disableHiddenApiChecks,
    ::initializeWebViewDebugging,
    ::initializeCoil,
    ::initializeFileSystemProviders,
    ::upgradeApp,
    ::initializeLiveDataObjects,
    ::initializeCustomTheme,
    ::initializeNightMode,
    ::createNotificationChannels
)

private fun initializeFirebase() {
//#ifdef NONFREE
    moe.sourceles.nonfree.FirebaseInitializer.initialize()
//#endif
}

private fun disableHiddenApiChecks() {
    HiddenApi.disableHiddenApiChecks()
}

private fun initializeWebViewDebugging() {
    if (BuildConfig.DEBUG) {
        WebView.setWebContentsDebuggingEnabled(true)
    }
}

private fun initializeFileSystemProviders() {
    FileSystemProviders.install()
    FileSystemProviders.overflowWatchEvents = true
    // SingletonContext.init() calls NameServiceClientImpl.initCache() which connects to network.
    AsyncTask.THREAD_POOL_EXECUTOR.execute {
        SingletonContext.init(
            Properties().apply {
                setProperty("jcifs.netbios.cachePolicy", "0")
                setProperty("jcifs.smb.client.maxVersion", "SMB1")
            }
        )
    }
    FtpClient.authenticator = FtpServerAuthenticator
    SftpClient.authenticator = SftpServerAuthenticator
    SmbClient.authenticator = SmbServerAuthenticator
    WebDavClient.authenticator = WebDavServerAuthenticator
}

private fun initializeLiveDataObjects() {
    // Force initialization of LiveData objects so that it won't happen on a background thread.
    StorageVolumeListLiveData.value
    Settings.FILE_LIST_DEFAULT_DIRECTORY.value
}

private fun initializeCustomTheme() {
    CustomThemeHelper.initialize(application)
}

private fun initializeNightMode() {
    NightModeHelper.initialize(application)
}

private fun createNotificationChannels() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        notificationManager.createNotificationChannels(
            listOf(
                backgroundActivityStartNotificationTemplate.channelTemplate,
                fileJobNotificationTemplate.channelTemplate,
                ftpServerServiceNotificationTemplate.channelTemplate
            ).map { it.create(application) }
        )
    }
}
