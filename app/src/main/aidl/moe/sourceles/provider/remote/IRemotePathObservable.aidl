package moe.sourceles.provider.remote;

import moe.sourceles.provider.remote.ParcelableException;
import moe.sourceles.util.RemoteCallback;

interface IRemotePathObservable {
    void addObserver(in RemoteCallback observer);

    void close(out ParcelableException exception);
}
