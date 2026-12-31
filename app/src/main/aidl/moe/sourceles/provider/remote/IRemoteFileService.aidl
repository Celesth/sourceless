package moe.sourceles.provider.remote;

import moe.sourceles.provider.remote.IRemoteFileSystem;
import moe.sourceles.provider.remote.IRemoteFileSystemProvider;
import moe.sourceles.provider.remote.IRemotePosixFileAttributeView;
import moe.sourceles.provider.remote.IRemotePosixFileStore;
import moe.sourceles.provider.remote.ParcelableObject;

interface IRemoteFileService {
    IRemoteFileSystemProvider getRemoteFileSystemProviderInterface(String scheme);

    IRemoteFileSystem getRemoteFileSystemInterface(in ParcelableObject fileSystem);

    IRemotePosixFileStore getRemotePosixFileStoreInterface(in ParcelableObject fileStore);

    IRemotePosixFileAttributeView getRemotePosixFileAttributeViewInterface(
        in ParcelableObject attributeView
    );
}
