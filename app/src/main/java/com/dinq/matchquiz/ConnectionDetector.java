package com.dinq.matchquiz;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

public class ConnectionDetector {
    private Context _context;

    ConnectionDetector(Context context) {
        this._context = context;
    }

    /* access modifiers changed from: package-private */
    public boolean isConnectingToInternet() {
        NetworkInfo[] info;
        ConnectivityManager connectivity = (ConnectivityManager) this._context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (!(connectivity == null || (info = connectivity.getAllNetworkInfo()) == null)) {
            for (NetworkInfo anInfo : info) {
                if (anInfo.getState() == NetworkInfo.State.CONNECTED) {
                    return true;
                }
            }
        }
        return false;
    }
}
