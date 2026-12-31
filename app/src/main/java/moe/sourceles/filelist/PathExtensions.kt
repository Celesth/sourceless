/*
 * Copyright (c) 2020 Hai Zhang <dreaming.in.code.zh@gmail.com>
 * All Rights Reserved.
 */

package moe.sourceles.filelist

import java8.nio.file.Path
import moe.sourceles.file.MimeType
import moe.sourceles.file.isSupportedArchive
import moe.sourceles.provider.archive.archiveFile
import moe.sourceles.provider.archive.isArchivePath
import moe.sourceles.provider.document.isDocumentPath
import moe.sourceles.provider.document.resolver.DocumentResolver
import moe.sourceles.provider.linux.isLinuxPath

val Path.name: String
    get() = fileName?.toString() ?: if (isArchivePath) archiveFile.fileName.toString() else "/"

fun Path.toUserFriendlyString(): String = if (isLinuxPath) toFile().path else toUri().toString()

fun Path.isArchiveFile(mimeType: MimeType): Boolean = !isArchivePath && mimeType.isSupportedArchive

val Path.isLocalPath: Boolean
    get() =
        isLinuxPath || (isDocumentPath && DocumentResolver.isLocal(this as DocumentResolver.Path))

val Path.isRemotePath: Boolean
    get() = !isLocalPath
