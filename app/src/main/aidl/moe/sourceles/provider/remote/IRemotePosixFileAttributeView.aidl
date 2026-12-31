package moe.sourceles.provider.remote;

import moe.sourceles.provider.common.ParcelableFileTime;
import moe.sourceles.provider.common.ParcelablePosixFileMode;
import moe.sourceles.provider.common.PosixGroup;
import moe.sourceles.provider.common.PosixUser;
import moe.sourceles.provider.remote.ParcelableException;
import moe.sourceles.provider.remote.ParcelableObject;

interface IRemotePosixFileAttributeView {
    ParcelableObject readAttributes(out ParcelableException exception);

    void setTimes(
        in ParcelableFileTime lastModifiedTime,
        in ParcelableFileTime lastAccessTime,
        in ParcelableFileTime createTime,
        out ParcelableException exception
    );

    void setOwner(in PosixUser owner, out ParcelableException exception);

    void setGroup(in PosixGroup group, out ParcelableException exception);

    void setMode(in ParcelablePosixFileMode mode, out ParcelableException exception);

    void setSeLinuxContext(in ParcelableObject context, out ParcelableException exception);

    void restoreSeLinuxContext(out ParcelableException exception);
}
