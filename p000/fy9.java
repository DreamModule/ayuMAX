package p000;

import kotlin.coroutines.Continuation;
import one.me.messages.list.loader.MessageModel;


public final class fy9 extends p6g implements br6 {
    public final /* synthetic */ sz9 X;
    public final /* synthetic */ MessageModel Y;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy9(sz9 sz9Var, MessageModel messageModel, Continuation continuation) {
        super(2, continuation);
        this.X = sz9Var;
        this.Y = messageModel;
    }

    @Override // p000.br6
    public final Object invoke(Object obj, Object obj2) {
        return ((fy9) l((zb4) obj, (Continuation) obj2)).n(b3h.a);
    }

    @Override // p000.ak0
    public final Continuation l(Object obj, Continuation continuation) {
        return new fy9(this.X, this.Y, continuation);
    }

    @Override // p000.ak0
    public final Object n(Object obj) {
        vs8 vs8Var;
        long j;
        int i;
        wk9 wk9Var;
        Number num;
        int i2;
        b3h b3hVar = b3h.a;
        ac4 ac4Var = ac4.a;
        int i3 = this.o;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pmj.b(obj);
            return b3hVar;
        }
        pmj.b(obj);
        nd2 nd2Var = (nd2) this.X.D1.a.getValue();
        if (nd2Var != null) {
            vs8 vs8Var2 = this.X.X;
            MessageModel messageModel = this.Y;
            this.o = 1;
            vs8Var2.getClass();
            kk8 kk8Var = kk8.d;
            boolean isGhostMode = false;
            try {
                wx5 prefsManager = DependencyContainer.a.getPreferencesManager();
                if (prefsManager != null && prefsManager instanceof idc) {
                    isGhostMode = ((idc) prefsManager).isGhostModeEnabled();
                }
            } catch (Exception e) {
            }
            long jR = nd2Var.r();
            if (messageModel.c <= jR && !(nd2Var.P() && nd2Var.S() && nd2Var.b.m > 0)) {
                String str = (String) vs8Var2.b;
                edb edbVar = c5j.a;
                if (edbVar != null && edbVar.b(kk8Var)) {
                    edbVar.c(kk8Var, str, "Message message=" + messageModel.n() + " is already read, curReadMark:" + jR, null);
                }
            } else if (!isGhostMode) {
                String str2 = (String) vs8Var2.b;
                edb edbVar2 = c5j.a;
                if (edbVar2 != null && edbVar2.b(kk8Var)) {
                    edbVar2.c(kk8Var, str2, kz1.h("Marking as read message=", messageModel.n()), null);
                }
                long j2 = messageModel.c;
                uh2 uh2Var = nd2Var.b;
                int i4 = uh2Var.m;
                long j3 = uh2Var.a;
                ild ildVar = (ild) ((o58) vs8Var2.c).getValue();
                Long l = new Long(messageModel.b);
                long jA = 0;
                if (l.longValue() == 0) {
                    l = null;
                }
                ild.e(ildVar, j3, j2, l != null ? l.longValue() : -1L, false, false, false, 64);
                mw4 mw4Var = mw4.REGULAR;
                mh2 mh2Var = (mh2) xfj.d(j2, nd2Var.b.n.d(mw4Var)).b;
                wk9 wk9Var2 = nd2Var.c;
                if (e1j.a(mh2Var, wk9Var2 != null ? (mh2) xfj.d(wk9Var2.getC(), nd2Var.b.n.d(mw4Var)).b : null)) {
                    if (wk9Var2 == null || messageModel.a != wk9Var2.a.a) {
                        vs8Var = vs8Var2;
                        i2 = i4;
                        jA = ((hm9) ((lp7) vs8Var.X).a).a(vs8Var.a, j2);
                    } else {
                        i2 = i4;
                        vs8Var = vs8Var2;
                    }
                    num = new Long(jA);
                    i = i2;
                    wk9Var = wk9Var2;
                    j = j3;
                } else {
                    vs8Var = vs8Var2;
                    hm9 hm9Var = (hm9) ((lp7) vs8Var.X).a;
                    j = j3;
                    long j4 = vs8Var.a;
                    long jR2 = nd2Var.r() + 1;
                    hm9Var.getClass();
                    i = i4;
                    c5j.c("hm9", "countMessagesFromTo chatId = %d, timeFrom = %d, timeTo = %d", Long.valueOf(j4), Long.valueOf(jR2), Long.valueOf(j2));
                    iv9 iv9Var = (iv9) hm9Var.a.c.d();
                    wk9Var = wk9Var2;
                    int iLongValue = i - ((int) ((Number) ulj.d(iv9Var.a, true, false, new ou9(j4, jR2, j2, iv9Var, 2, 0))).longValue());
                    num = new Integer(iLongValue >= 0 ? iLongValue : 0);
                }
                ((la3) ((o58) vs8Var.d).getValue()).j().s0(num.intValue(), vs8Var.a);
                if (wk9Var == null || messageModel.a != wk9Var.a.a || i == 0) {
                    ((teb) ((o58) vs8Var.o).getValue()).e(j, null);
                } else {
                    ((teb) ((o58) vs8Var.o).getValue()).a(j);
                }
            } else {
                long j2 = messageModel.c;
                uh2 uh2Var = nd2Var.b;
                long j3 = uh2Var.a;
                ild ildVar = (ild) ((o58) vs8Var2.c).getValue();
                Long l = new Long(messageModel.b);
                if (l.longValue() == 0) {
                    l = null;
                }
                ild.e(ildVar, j3, j2, l != null ? l.longValue() : -1L, false, false, false, 64);
            }
            if (b3hVar == ac4Var) {
                return ac4Var;
            }
        }
        return b3hVar;
    }
}