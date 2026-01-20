package p000;

import android.content.Context;
import android.text.SpannableString;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import ru.ok.tamtam.android.prefs.PmsKey;


public final class ugc implements vue {
    public static final /* synthetic */ z28[] x0;
    public final o58 X;
    public final spf Y;
    public final x07 Z;
    public final cy0 a;
    public final mbg b;
    public final yah c;
    public final o58 d;
    public final o58 o;
    public final AtomicBoolean t0;
    public final spf u0;
    public final AtomicReference v0;
    public final String w0;

    static {
        hfa hfaVar = new hfa(ugc.class, "presencesJob", "getPresencesJob()Lkotlinx/coroutines/Job;");
        ctd.a.getClass();
        x0 = new z28[]{hfaVar};
    }

    public ugc(o58 o58Var, o58 o58Var2, cy0 cy0Var, o58 o58Var3, mbg mbgVar, yah yahVar) {
        this.a = cy0Var;
        this.b = mbgVar;
        this.c = yahVar;
        this.d = o58Var;
        this.o = o58Var2;
        this.X = o58Var3;
        spf spfVarA = tpf.a(null);
        this.Y = spfVarA;
        this.Z = hlj.b();
        this.t0 = new AtomicBoolean(false);
        this.u0 = tpf.a(0);
        this.v0 = new AtomicReference(null);
        this.w0 = ugc.class.getName();
        j9b j9bVar = (j9b) mbgVar;
        s9j.g(yahVar, j9bVar.b(), null, new rgc(this, null), 2);
        r83 r83Var = new r83(spfVarA, 12);
        int i = ta5.d;
        eg0.g(gu0.v(new m96(gu0.f(new o76(aoj.g(2, za5.SECONDS), r83Var, null)), new sgc(this, null), 1), j9bVar.a()), yahVar);
    }

    public final CharSequence a(long j, mgc mgcVar) {
        if (mgcVar == null) {
            mgcVar = ((qgc) this.d.getValue()).a(j);
        }
        int i = mgcVar.a;
        int iOrdinal = mgcVar.b.ordinal();
        o58 o58Var = this.o;
        boolean isGhostMode = false;
        try {
            idc idcVar = (idc) ((gre) ((qgc) this.d.getValue()).a.getValue());
            if (idcVar != null) {
                isGhostMode = idcVar.isGhostModeEnabled();
            }
        } catch (Exception e) {
        }
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    return ((ydb) o58Var.getValue()).a.getString(ffd.presence_was_recently);
                }
                if (iOrdinal == 3) {
                    return ((ydb) o58Var.getValue()).a.getString(ffd.presence_was_long_ago);
                }
                throw new NoWhenBranchMatchedException();
            }
            if (isGhostMode) {
                ydb ydbVar = (ydb) o58Var.getValue();
                long j2 = i * 1000;
                qi8 qi8Var = ydbVar.c;
                i41 i41VarE = hp6.e(j2, qi8Var.j());
                Context context2 = ydbVar.a;
                Locale localeU = qi8Var.u();
                String[] strArr = lig.b;
                int i2 = i41VarE.b;
                long j3 = i41VarE.c;
                switch (t02.t(i2)) {
                    case 0:
                        return context2.getString(ffd.tt_dates_right_now);
                    case 1:
                        return context2.getString(ffd.tt_dates_minutes_last_seen, Integer.valueOf((int) j3));
                    case 2:
                        return context2.getString(ffd.tt_dates_hours_last_seen, Integer.valueOf((int) j3));
                    case 3:
                        return j3 == 0 ? context2.getString(ffd.tt_dates_yesterday_at_last_seen_no_time) : String.format(context2.getString(ffd.tt_dates_yesterday_at), hp6.b(context2, j3, localeU));
                    case 4:
                        return context2.getString(ffd.tt_dates_days_last_seen, Integer.valueOf((int) j3));
                    case 5:
                        return context2.getString(ffd.tt_dates_weeks_last_seen, Integer.valueOf((int) j3));
                    case 6:
                        return context2.getString(ffd.tt_dates_months_last_seen, Integer.valueOf((int) j3));
                    case 7:
                    case 8:
                        return context2.getString(ffd.tt_dates_full_last_seen_u, hp6.g(localeU, j3, t02.d(i2, 8)));
                    case 9:
                        return context2.getString(ffd.presence_was_long_ago);
                    default:
                        return "";
                }
            }
            Context context = ((ydb) o58Var.getValue()).a;
            String string = context.getString(ffd.tt_contact_status_online);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new ljg(pc3.t0.n(context).j(), new s1a(24)), 0, string.length(), 33);
            return spannableString;
        }
        ydb ydbVar = (ydb) o58Var.getValue();
        long j2 = i * 1000;
        qi8 qi8Var = ydbVar.c;
        i41 i41VarE = hp6.e(j2, qi8Var.j());
        Context context2 = ydbVar.a;
        Locale localeU = qi8Var.u();
        String[] strArr = lig.b;
        int i2 = i41VarE.b;
        long j3 = i41VarE.c;
        switch (t02.t(i2)) {
            case 0:
                return context2.getString(ffd.tt_dates_right_now);
            case 1:
                return context2.getString(ffd.tt_dates_minutes_last_seen, Integer.valueOf((int) j3));
            case 2:
                return context2.getString(ffd.tt_dates_hours_last_seen, Integer.valueOf((int) j3));
            case 3:
                return j3 == 0 ? context2.getString(ffd.tt_dates_yesterday_at_last_seen_no_time) : String.format(context2.getString(ffd.tt_dates_yesterday_at), hp6.b(context2, j3, localeU));
            case 4:
                return context2.getString(ffd.tt_dates_days_last_seen, Integer.valueOf((int) j3));
            case 5:
                return context2.getString(ffd.tt_dates_weeks_last_seen, Integer.valueOf((int) j3));
            case 6:
                return context2.getString(ffd.tt_dates_months_last_seen, Integer.valueOf((int) j3));
            case 7:
            case 8:
                return context2.getString(ffd.tt_dates_full_last_seen_u, hp6.g(localeU, j3, t02.d(i2, 8)));
            case 9:
                return context2.getString(ffd.presence_was_long_ago);
            default:
                return "";
        }
    }

    public final long b() {
        spf spfVar;
        Object value;
        int iIntValue;
        do {
            spfVar = this.u0;
            value = spfVar.getValue();
            iIntValue = ((Number) value).intValue();
            if (iIntValue == 0) {
                iIntValue = ((Number) ulj.d(((n54) ((x1e) this.X.getValue()).a()).a, true, false, new j53(20))).intValue();
            }
        } while (!spfVar.c(value, Integer.valueOf(iIntValue)));
        int i = ta5.d;
        return aoj.g(iIntValue, za5.SECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r18 = this;
            r0 = r18
            java.lang.String r1 = "PresenceController"
            java.lang.String r2 = "moveOnlineToLastSeen"
            p000.c5j.d(r1, r2)
            uea r1 = new uea
            r1.<init>()
            o58 r2 = r0.d
            java.lang.Object r2 = r2.getValue()
            qgc r2 = (p000.qgc) r2
            uea r3 = new uea
            java.util.concurrent.ConcurrentHashMap r2 = r2.b
            int r4 = r2.size()
            r3.<init>(r4)
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L29:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L51
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Number r5 = (java.lang.Number) r5
            long r5 = r5.longValue()
            java.lang.Object r4 = r4.getValue()
            mfa r4 = (p000.mfa) r4
            java.lang.Object r4 = r4.getValue()
            mgc r4 = (p000.mgc) r4
            if (r4 == 0) goto L29
            r3.g(r5, r4)
            goto L29
        L51:
            long[] r2 = r3.b
            java.lang.Object[] r4 = r3.c
            long[] r3 = r3.a
            int r5 = r3.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto Lb1
            r7 = 0
        L5d:
            r8 = r3[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto Lac
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L77:
            if (r12 >= r10) goto La9
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto La0
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r2[r13]
            r13 = r4[r13]
            mgc r13 = (p000.mgc) r13
            vgc r6 = r13.b
            r17 = r11
            vgc r11 = p000.vgc.c
            if (r6 != r11) goto La2
            mgc r6 = new mgc
            int r11 = r13.a
            vgc r13 = p000.vgc.b
            r6.<init>(r11, r13)
            r1.j(r14, r6)
            goto La2
        La0:
            r17 = r11
        La2:
            long r8 = r8 >> r17
            int r12 = r12 + 1
            r11 = r17
            goto L77
        La9:
            r6 = r11
            if (r10 != r6) goto Lb1
        Lac:
            if (r7 == r5) goto Lb1
            int r7 = r7 + 1
            goto L5d
        Lb1:
            r0.e(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ugc.c():void");
    }

    @Override // p000.vue
    public final void d(int i) {
        AtomicBoolean atomicBoolean = this.t0;
        if (i != 1) {
            atomicBoolean.set(true);
        } else if (atomicBoolean.get()) {
            c();
            atomicBoolean.set(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0119 A[PHI: r3
  0x0119: PHI (r3v7 int) = (r3v6 int), (r3v8 int) binds: [B:43:0x00e9, B:51:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(p000.uea r27) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ugc.e(uea):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(p000.uea r17) {
        /*
            r16 = this;
            r0 = r17
            edb r1 = p000.c5j.a
            if (r1 != 0) goto L7
            goto L1d
        L7:
            kk8 r2 = p000.kk8.d
            boolean r3 = r1.b(r2)
            if (r3 == 0) goto L1d
            int r3 = r0.e
            java.lang.String r4 = "onContactPresence, presence.count() = "
            java.lang.String r3 = p000.j27.g(r3, r4)
            r4 = 0
            java.lang.String r5 = "PresenceController"
            r1.c(r2, r5, r3, r4)
        L1d:
            boolean r1 = r0.f()
            if (r1 == 0) goto L24
            return
        L24:
            uea r1 = new uea
            int r2 = r0.e
            r1.<init>(r2)
            long[] r2 = r0.b
            java.lang.Object[] r3 = r0.c
            long[] r0 = r0.a
            int r4 = r0.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L78
            r6 = 0
        L37:
            r7 = r0[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L7b
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = 0
        L51:
            if (r11 >= r9) goto L75
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L71
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            ngc r12 = (p000.ngc) r12
            mgc r15 = new mgc
            int r5 = r12.a
            vgc r12 = r12.b
            r15.<init>(r5, r12)
            r1.g(r13, r15)
        L71:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L51
        L75:
            if (r9 != r10) goto L78
            goto L7b
        L78:
            r0 = r16
            goto L80
        L7b:
            if (r6 == r4) goto L78
            int r6 = r6 + 1
            goto L37
        L80:
            r0.e(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ugc.f(uea):void");
    }

    public final void g(long j, mgc mgcVar) {
        Object value;
        int i;
        Object value2;
        qgc qgcVar = (qgc) this.d.getValue();
        ConcurrentHashMap concurrentHashMap = qgcVar.b;
        idc idcVar = (idc) ((gre) qgcVar.a.getValue());
        idcVar.getClass();
        boolean isGhostMode = idcVar.isGhostModeEnabled();
        if (isGhostMode && mgcVar.b == vgc.c) {
            mgcVar = new mgc(mgcVar.a, vgc.b);
        }
        if (idcVar.j(PmsKey.f148presenceseeneq, false)) {
            ((mfa) concurrentHashMap.computeIfAbsent(Long.valueOf(j), new pi(27, new g3b(15, mgcVar)))).setValue(mgcVar);
            return;
        }
        mgc mgcVar2 = (mgc) ((mfa) concurrentHashMap.computeIfAbsent(Long.valueOf(j), new pgc())).getValue();
        if (mgcVar2 == null || (i = mgcVar2.a) <= mgcVar.a) {
            mfa mfaVar = (mfa) concurrentHashMap.computeIfAbsent(Long.valueOf(j), new pgc());
            do {
                value = mfaVar.getValue();
            } while (!mfaVar.c(value, mgcVar));
            return;
        }
        mfa mfaVar2 = (mfa) concurrentHashMap.computeIfAbsent(Long.valueOf(j), new pgc());
        do {
            value2 = mfaVar2.getValue();
        } while (!mfaVar2.c(value2, new mgc(i, mgcVar.b)));
    }
}