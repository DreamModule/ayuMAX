package p000;


public final class mgc {
    public static final mgc c = new mgc(0, vgc.b);
    public final int a;
    public final vgc b;

    public mgc(int i, vgc vgcVar) {
        this.a = i;
        this.b = vgcVar;
    }

    public final boolean a() {
        return this.b == vgc.c;
    }

    public final String toString() {
        return "Presence(seen=" + this.a + ", status=" + this.b + ")";
    }
}