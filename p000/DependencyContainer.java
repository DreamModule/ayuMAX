package p000;


public final class DependencyContainer extends aq implements iq3 {
    public static final DependencyContainer a = new DependencyContainer();

    public final dd getAccountManager() {
        return (dd) getAccessor().c(80);
    }

    public final zg getAnalytics() {
        return (zg) getAccessor().c(199);
    }

    public final t5b getAuthManager() {
        return (t5b) getAccessor().c(73);
    }

    public final wc4 getCacheManager() {
        return (wc4) getAccessor().c(75);
    }

    public final iz4 getConfigManager() {
        return (iz4) getAccessor().c(62);
    }

    public final wx5 getPreferencesManager() {
        return (wx5) getAccessor().c(53);
    }

    public final m36 getContextProvider() {
        return (m36) getAccessor().c(121);
    }

    public final fl7 getLifecycleManager() {
        return (fl7) getAccessor().f();
    }

    public final th8 getNetworkManager() {
        return (th8) getAccessor().c(497);
    }

    public final m79 getDatabaseManager() {
        return (m79) getAccessor().c(657);
    }

    public final lgc getMediaManager() {
        return (lgc) getAccessor().c(100);
    }

    public final u9b getRootController() {
        return (u9b) getAccessor().c(681);
    }

    public final bag getNotificationManager() {
        return (bag) getAccessor().c(59);
    }

    public final cr8 getStorageManager() {
        return (cr8) getAccessor().c(180);
    }
}