/*
 * Copyright (c) 2023 Hai Zhang <dreaming.in.code.zh@gmail.com>
 * All Rights Reserved.
 */

package moe.sourceles.provider.archive

import android.content.Context
import java8.nio.file.Path
import moe.sourceles.fileaction.ArchivePasswordDialogActivity
import moe.sourceles.fileaction.ArchivePasswordDialogFragment
import moe.sourceles.provider.common.UserAction
import moe.sourceles.provider.common.UserActionRequiredException
import moe.sourceles.util.createIntent
import moe.sourceles.util.putArgs
import kotlin.coroutines.Continuation
import kotlin.coroutines.resume

class ArchivePasswordRequiredException(
    private val file: Path,
    reason: String?
) :
    UserActionRequiredException(file.toString(), null, reason) {

    override fun getUserAction(continuation: Continuation<Boolean>, context: Context): UserAction {
        return UserAction(
            ArchivePasswordDialogActivity::class.createIntent().putArgs(
                ArchivePasswordDialogFragment.Args(file) { continuation.resume(it) }
            ), ArchivePasswordDialogFragment.getTitle(context),
            ArchivePasswordDialogFragment.getMessage(file, context)
        )
    }
}
