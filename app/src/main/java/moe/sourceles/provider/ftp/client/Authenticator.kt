/*
 * Copyright (c) 2022 Hai Zhang <dreaming.in.code.zh@gmail.com>
 * All Rights Reserved.
 */

package moe.sourceles.provider.ftp.client

interface Authenticator {
    fun getPassword(authority: Authority): String?
}
