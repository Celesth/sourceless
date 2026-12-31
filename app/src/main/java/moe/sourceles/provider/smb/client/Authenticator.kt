/*
 * Copyright (c) 2020 Hai Zhang <dreaming.in.code.zh@gmail.com>
 * All Rights Reserved.
 */

package moe.sourceles.provider.smb.client

interface Authenticator {
    fun getPassword(authority: Authority): String?
}
