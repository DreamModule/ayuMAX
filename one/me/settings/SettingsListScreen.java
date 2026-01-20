package one.me.settings;

import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import one.me.sdk.sections.SectionRecyclerWidget;
import org.apache.http.HttpStatus;
import p000.a1f;
import p000.aaj;
import p000.cc4;
import p000.cm5;
import p000.cpc;
import p000.cre;
import p000.ctd;
import p000.cwe;
import p000.d1f;
import p000.du3;
import p000.e1f;
import p000.e8;
import p000.es7;
import p000.f1f;
import p000.f4j;
import p000.fm4;
import p000.g1f;
import p000.gu0;
import p000.h1f;
import p000.h4b;
import p000.hc0;
import p000.hlc;
import p000.i1f;
import p000.iwe;
import p000.iyc;
import p000.j1f;
import p000.j27;
import p000.j9b;
import p000.je0;
import p000.jld;
import p000.k0f;
import p000.kn;
import p000.ktb;
import p000.kw7;
import p000.kwe;
import p000.l0f;
import p000.l88;
import p000.lg0;
import p000.ln;
import p000.lwe;
import p000.m96;
import p000.mbg;
import p000.mg0;
import p000.mt0;
import p000.n0d;
import p000.n4f;
import p000.n8g;
import p000.nth;
import p000.o58;
import p000.o78;
import p000.oib;
import p000.owe;
import p000.p6j;
import p000.pld;
import p000.py5;
import p000.s9j;
import p000.sx7;
import p000.uve;
import p000.v91;
import p000.vve;
import p000.wx5;
import p000.x07;
import p000.xee;
import p000.y0f;
import p000.y69;
import p000.yab;
import p000.yah;
import p000.ymb;
import p000.yzb;
import p000.z1f;
import p000.z28;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lone/me/settings/SettingsListScreen;", "Lone/me/sdk/sections/SectionRecyclerWidget;", "Lk0f;", "Lkn;", "Ldu3;", "Ly69;", "Lje0;", "Lxee;", "<init>", "()V", "settings-screen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)

public final class SettingsListScreen extends SectionRecyclerWidget implements k0f, kn, du3, y69, je0, xee {
    public static final /* synthetic */ z28[] B0 = {new iyc(SettingsListScreen.class, "settingsCollapsingContent", "getSettingsCollapsingContent()Lone/me/settings/ui/collapsingtoolbar/SettingsTopBarContent;", 0), j27.e(ctd.a, SettingsListScreen.class, "settingsPinnedToolbar", "getSettingsPinnedToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0)};
    public final v91 A0;
    public final n8g X;
    public final o58 Y;
    public final jld Z;
    public final es7 d = es7.f;
    public final o58 o;
    public final jld t0;
    public final Object u0;
    public final o58 v0;
    public final o58 w0;
    public final ExecutorService x0;
    public ln y0;
    public final l0f z0;

    public SettingsListScreen() {
        y0f y0fVar = y0f.a;
        this.o = y0fVar.getAccessor().d(494);
        this.X = new n8g(new cre(16));
        this.Y = createViewModelLazy(owe.class, new hlc(24, j1f.Z));
        this.Z = viewBinding(oib.j);
        this.t0 = viewBinding(oib.i);
        this.u0 = e8.b(3, new n0d(27, this));
        this.v0 = y0fVar.getAccessor().d(15);
        this.w0 = y0fVar.getAccessor().d(HttpStatus.SC_LENGTH_REQUIRED);
        ExecutorService executorServiceA = ((yab) y0fVar.getAccessor().c(78)).a();
        this.x0 = executorServiceA;
        this.z0 = new l0f(this, executorServiceA);
        this.A0 = new v91(executorServiceA, 5);
        pld pldVar = E0().F0;
        l88 l88VarP = this.lifecycleOwner.p();
        o78 o78Var = o78.d;
        gu0.x(new m96(mt0.b(pldVar, l88VarP, o78Var), new f1f(null, this), 1), getLifecycleScope());
        gu0.x(new m96(mt0.b(E0().H0, this.lifecycleOwner.p(), o78Var), new g1f(null, this), 1), getLifecycleScope());
    }

    @Override // p000.k0f
    public final void A(long j) {
    }

    @Override // one.me.sdk.sections.SectionRecyclerWidget
    /* renamed from: B0, reason: from getter */
    public final l0f getZ0() {
        return this.z0;
    }

    public final n4f D0() {
        return (n4f) this.Z.E(this, B0[0]);
    }

    public final owe E0() {
        return (owe) this.Y.getValue();
    }

    @Override // p000.in
    public final void e0(ln lnVar, int i) {
        float fAbs = Math.abs(i) / lnVar.getTotalScrollRange();
        ((ymb) this.t0.E(this, B0[1])).setTitleAlpha(fAbs);
        D0().setAlpha(1.0f - fAbs);
    }

    @Override // p000.du3
    public final void g(int i, Bundle bundle) {
        owe oweVarE0 = E0();
        cm5 cm5Var = oweVarE0.C0;
        if (i != oib.d) {
            if (i == oib.c) {
                nth.q(cm5Var, z1f.b);
                return;
            } else {
                if (i == oib.b) {
                    oweVarE0.y();
                    return;
                }
                return;
            }
        }
        Long lW = oweVarE0.w();
        if (lW != null) {
            long jLongValue = lW.longValue();
            d1f.c.getClass();
            hc0.n(":neuro-avatars?id=" + jLongValue, cm5Var);
        }
    }

    @Override // p000.xee
    public final void g0() {
        nth.q(E0().D0, a1f.a);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final es7 getD() {
        return this.d;
    }

    @Override // p000.k0f
    public final void h(long j) {
        fm4 fm4Var;
        owe oweVarE0 = E0();
        x07 x07Var = oweVarE0.K0;
        if (j == uve.FOLDERS.a) {
            d1f.c.getClass();
            fm4Var = new fm4(":settings/folder-list");
        } else if (j == uve.APPEARANCE.a) {
            mg0 mg0Var = (mg0) oweVarE0.A0.getValue();
            mg0Var.h.O(mg0Var, mg0.i[0], s9j.f((yah) mg0Var.d.getValue(), ((j9b) ((mbg) mg0Var.c.getValue())).a(), cc4.b, new lg0(mg0Var, null)));
            d1f.c.getClass();
            fm4Var = new fm4(":settings/appearance");
        } else if (j == uve.NOTIFICATIONS.a) {
            d1f.c.getClass();
            fm4Var = new fm4(":settings/notifications");
        } else if (j == uve.PRIVACY.a) {
            d1f.c.getClass();
            fm4Var = new fm4(":settings/privacy");
        } else if (j == uve.DEVICES.a) {
            if (!((py5) ((wx5) oweVarE0.y0.getValue())).B()) {
                return;
            }
            d1f.c.getClass();
            fm4Var = new fm4(":settings/devices");
        } else if (j == uve.MESSAGES.a) {
            d1f.c.getClass();
            fm4Var = new fm4(":settings/messages");
        } else if (j == uve.SUPPORT.a) {
            d1f.c.getClass();
            fm4Var = new fm4(":webview/faq");
        } else if (j == uve.BATTERY.a) {
            d1f.c.getClass();
            fm4Var = new fm4(":settings/media");
        } else if (j == uve.STORAGE.a) {
            d1f.c.getClass();
            fm4Var = new fm4(":settings/caching");
        } else if (j == uve.ABOUT.a) {
            d1f.c.getClass();
            fm4Var = new fm4(":settings/aboutapp");
        } else if (j == uve.AYUMAX.a) {
            d1f.c.getClass();
            fm4Var = new fm4(":settings/ayumax");
        } else {
            if (j == uve.INVITE_FRIENDS.a) {
                z28[] z28VarArr = owe.N0;
                sx7 sx7Var = (sx7) x07Var.E(oweVarE0, z28VarArr[0]);
                if (sx7Var == null || !sx7Var.isActive()) {
                    ((kw7) oweVarE0.w0.getValue()).a("click_link", "main", "invite_friends");
                    x07Var.O(oweVarE0, z28VarArr[0], nth.n(oweVarE0, ((j9b) oweVarE0.u()).c().plus(oweVarE0.t()), new kwe(oweVarE0, null), 2));
                    return;
                }
                return;
            }
            if (j == uve.SAVED_MESSAGES.a) {
                nth.n(oweVarE0, ((j9b) oweVarE0.u()).a().plus(oweVarE0.t()), new lwe(oweVarE0, null), 2);
                return;
            }
            vve vveVar = (vve) oweVarE0.M0.c((int) j);
            if (vveVar == null) {
                return;
            }
            Long l = vveVar.c;
            String str = vveVar.d;
            if (l == null) {
                if (str != null) {
                    d1f.c.p0().b(":link-intercept", aaj.c(new ktb("link", Uri.parse(str))));
                    return;
                }
                return;
            }
            d1f d1fVar = d1f.c;
            long jLongValue = l.longValue();
            String str2 = vveVar.e;
            d1fVar.getClass();
            StringBuilder sb = new StringBuilder(":webapp:root?bot_id=");
            sb.append(jLongValue);
            sb.append("&entry_point=settings");
            if (str2 != null && str2.length() != 0) {
                sb.append("&start_param=");
                sb.append(str2);
            }
            fm4Var = new fm4(sb.toString());
        }
        nth.q(oweVarE0.C0, fm4Var);
    }

    @Override // p000.a94
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 333 && i2 == -1) {
            owe oweVarE0 = E0();
            s9j.g(oweVarE0.a, ((j9b) oweVarE0.u()).b().plus(oweVarE0.t()), null, new cwe(oweVarE0, intent != null ? intent.getData() : null, null), 2);
        }
    }

    @Override // p000.a94
    public final void onAttach(View view) {
        super.onAttach(view);
        E0().s();
    }

    @Override // one.me.sdk.arch.Widget, p000.a94
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        e1f e1fVar = new e1f(this, 0);
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(getContext(), null);
        coordinatorLayout.setId(oib.f);
        coordinatorLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        p6j.b(new cpc(3, null, 1), coordinatorLayout);
        e1fVar.invoke(coordinatorLayout);
        return coordinatorLayout;
    }

    @Override // p000.a94
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 158 && ((yzb) this.v0.getValue()).c(strArr)) {
            E0().y();
        }
        E0().s();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ln lnVar = this.y0;
        if (lnVar != null) {
            lnVar.a(f4j.g(this, lnVar, getViewLifecycleOwner()));
        }
        int i = 0;
        int i2 = 0;
        D0().setAvatarClickedListener(new h4b(i2, E0(), owe.class, "openUserAvatars", "openUserAvatars()V", i, 5));
        D0().setNicknameClickListener(new h4b(i2, E0(), owe.class, "copyProfileLink", "copyProfileLink()V", i, 6));
        D0().setUserPhoneClickListener(new h4b(i2, E0(), owe.class, "copyUserPhone", "copyUserPhone()V", i, 7));
        gu0.x(new m96(mt0.b(E0().C0, this.lifecycleOwner.p(), o78.o), new i1f(null, this), 1), getViewLifecycleScope());
        gu0.x(new m96(mt0.b(E0().D0, getViewLifecycleOwner().p(), o78.d), new h1f(null, this), 1), getViewLifecycleScope());
    }

    @Override // p000.y69
    public final void r(String str, RectF rectF, Rect rect) {
        E0().x(str, rectF);
    }

    @Override // p000.je0
    public final void s(String str, RectF rectF, Rect rect) {
        owe oweVarE0 = E0();
        s9j.g(oweVarE0.a, ((j9b) oweVarE0.u()).b().plus(oweVarE0.t()), null, new iwe(oweVarE0, rectF, null), 2);
    }

    @Override // one.me.sdk.sections.SectionRecyclerWidget
    /* renamed from: z0, reason: from getter */
    public final v91 getA0() {
        return this.A0;
    }
}