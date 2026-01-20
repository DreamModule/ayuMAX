package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class vgc {
    public static final vgc b;
    public static final vgc c;
    public static final /* synthetic */ vgc[] d;
    public static final /* synthetic */ al5 o;
    public final byte a;

    static {
        vgc vgcVar = new vgc("OFFLINE", 0, (byte) 0);
        b = vgcVar;
        vgc vgcVar2 = new vgc("ONLINE", 1, (byte) 1);
        c = vgcVar2;
        vgc[] vgcVarArr = {vgcVar, vgcVar2, new vgc("WAS_RECENTLY", 2, (byte) 2), new vgc("WAS_LONG_AGO", 3, (byte) 3)};
        d = vgcVarArr;
        o = new al5(vgcVarArr);
    }

    public vgc(String str, int i, byte b2) {
        this.a = b2;
    }

    public static vgc valueOf(String str) {
        return (vgc) Enum.valueOf(vgc.class, str);
    }

    public static vgc[] values() {
        return (vgc[]) d.clone();
    }
}