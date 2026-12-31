/*
 * Copyright (c) 2019 Hai Zhang <dreaming.in.code.zh@gmail.com>
 * All Rights Reserved.
 */

package moe.sourceles.filelist

import android.content.Intent
import android.os.Bundle
import java8.nio.file.Path
import moe.sourceles.app.AppActivity
import moe.sourceles.app.application
import moe.sourceles.file.MimeType
import moe.sourceles.file.asMimeTypeOrNull
import moe.sourceles.file.fileProviderUri
import moe.sourceles.filejob.FileJobService
import moe.sourceles.provider.archive.isArchivePath
import moe.sourceles.util.createViewIntent
import moe.sourceles.util.extraPath
import moe.sourceles.util.startActivitySafe

class OpenFileActivity : AppActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val intent = intent
        val path = intent.extraPath
        val mimeType = intent.type?.asMimeTypeOrNull()
        if (path != null && mimeType != null) {
            openFile(path, mimeType)
        }
        finish()
    }

    private fun openFile(path: Path, mimeType: MimeType) {
        if (path.isArchivePath) {
            FileJobService.open(path, mimeType, false, this)
        } else {
            val intent = path.fileProviderUri.createViewIntent(mimeType)
                .addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
                .apply { extraPath = path }
            startActivitySafe(intent)
        }
    }

    companion object {
        private const val ACTION_OPEN_FILE = "moe.sourceles.intent.action.OPEN_FILE"

        fun createIntent(path: Path, mimeType: MimeType): Intent =
            Intent(ACTION_OPEN_FILE)
                .setPackage(application.packageName)
                .setType(mimeType.value)
                .apply { extraPath = path }
    }
}
