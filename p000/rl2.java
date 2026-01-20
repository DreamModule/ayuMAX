package p000;

import one.me.sdk.tasks.chat.InvalidChatMarkException;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;


public final class rl2 extends vm implements edg, b0c {
    public final long X;
    public final boolean Y;
    public final boolean Z;
    public final long d;
    public final long o;
    public final boolean t0;
    public final String u0;

    public rl2(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3) {
        super(j);
        this.d = j2;
        this.o = j3;
        this.X = j4;
        this.Y = z;
        this.Z = z2;
        this.t0 = z3;
        this.u0 = rl2.class.getName();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00af, code lost:
    
        if (r10 < (r1.m(ru.ok.tamtam.android.prefs.PmsKey.f173setunreadtimeout, 31536000) * 1000)) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    @Override // p000.b0c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c() {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.rl2.c():int");
    }

    @Override // p000.b0c
    public final void d() {
        r().d(this.a);
    }

    @Override // p000.b0c
    public final byte[] e() {
        boolean isGhostMode = false;
        try {
            wx5 prefsManager = DependencyContainer.a.getPreferencesManager();
            if (prefsManager != null && prefsManager instanceof idc) {
                isGhostMode = ((idc) prefsManager).isGhostModeEnabled();
            }
        } catch (Exception e) {
        }
        if (isGhostMode && !this.Y && !this.t0) {
            return null;
        }
        Tasks.ChatMark chatMark = new Tasks.ChatMark();
        chatMark.requestId = this.a;
        chatMark.chatId = 0L;
        chatMark.chatServerId = this.d;
        chatMark.mark = this.o;
        chatMark.messageId = this.X;
        chatMark.setAsUnread = this.Y;
        chatMark.awaitChatInCache = this.Z;
        chatMark.isReadReaction = this.t0;
        return bp9.toByteArray(chatMark);
    }

    @Override // p000.b0c
    public final int f() {
        return 1000000;
    }

    @Override // p000.edg
    public final void g(icg icgVar) {
        wk9 wk9Var;
        sl2 sl2Var = (sl2) icgVar;
        nd2 nd2VarK = l().K(this.d);
        if (sl2Var.o != null) {
            String str = this.u0;
            edb edbVar = c5j.a;
            if (edbVar != null) {
                kk8 kk8Var = kk8.o;
                if (edbVar.b(kk8Var)) {
                    edbVar.c(kk8Var, str, "reaction read result " + sl2Var.o + "!", null);
                }
            }
        }
        if (this.t0 && sl2Var.o == null) {
            c5j.s(this.u0, "invalid response for isReadReaction=true: " + sl2Var, new Object[0]);
            wm wmVar = this.c;
            if (wmVar == null) {
                wmVar = null;
            }
            ((qab) ((ym5) wmVar.w.getValue())).a(new InvalidChatMarkException("READ_REACTION but success is missed"));
        }
        long j = sl2Var.c;
        if (!this.t0 && j < 0) {
            c5j.s(this.u0, "response.mark is negative " + sl2Var, new Object[0]);
            wm wmVar2 = this.c;
            if (wmVar2 == null) {
                wmVar2 = null;
            }
            ym5 ym5Var = (ym5) wmVar2.w.getValue();
            long j2 = this.d;
            long j3 = this.o;
            StringBuilder sbK = t02.k(j2, "mark is negative chat_id=", ",orig=");
            sbK.append(j3);
            sbK.append(",mark=");
            sbK.append(j);
            ((qab) ym5Var).a(new InvalidChatMarkException(sbK.toString()));
            j = this.o;
        }
        long j4 = j;
        if (j4 < this.o && !this.Y) {
            c5j.c(this.u0, "onSuccess, received read mark less than our read mark", new Object[0]);
        } else if (nd2VarK != null) {
            l().u0(nd2VarK.a, p().a.s(), j4, sl2Var.d, true);
        }
        if (nd2VarK == null || sl2Var.d <= 0 || (wk9Var = nd2VarK.c) == null || wk9Var.a.c != j4) {
            return;
        }
        wm wmVar3 = this.c;
        sj2.a((sj2) (wmVar3 != null ? wmVar3 : null).L.getValue(), nd2VarK.a, nd2VarK.b.a, nd2VarK.c.a.c, 0L, mw4.REGULAR);
        i().e(nd2VarK.b.a);
    }

    @Override // p000.b0c
    public final long getId() {
        return this.a;
    }

    @Override // p000.b0c
    public final c0c getType() {
        return c0c.w0;
    }

    @Override // p000.vm
    public final j2 h() {
        hj2 hj2Var = new hj2(wob.c1, 6);
        hj2Var.y(this.d, ApiProtocol.PARAM_CHAT_ID);
        hj2Var.y(this.o, "mark");
        long j = this.X;
        if (j != -1) {
            hj2Var.y(j, "messageId");
        }
        hj2Var.A("type", this.Y ? "SET_AS_UNREAD" : this.t0 ? "READ_REACTION" : "READ_MESSAGE");
        return hj2Var;
    }

    @Override // p000.edg
    public final void k(nbg nbgVar) {
        j().c(new jk0(this.a, nbgVar));
        if (woj.a(nbgVar.b)) {
            return;
        }
        d();
    }
}