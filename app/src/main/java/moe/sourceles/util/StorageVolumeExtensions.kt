package moe.sourceles.util

import android.os.storage.StorageVolume
import moe.sourceles.compat.directoryCompat

val StorageVolume.isMounted: Boolean
    get() = directoryCompat != null
