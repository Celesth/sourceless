package moe.sourceles.provider.remote;

import moe.sourceles.provider.remote.ParcelableException;

interface IRemoteFileSystem {
    void close(out ParcelableException exception);
}
