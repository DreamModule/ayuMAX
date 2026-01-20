package one.me.settings.ayumax;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import p000.aji;
import p000.c2f;
import p000.ctd;
import p000.dda;
import p000.dke;
import p000.du3;
import p000.es7;
import p000.gmb;
import p000.gu0;
import p000.hlc;
import p000.iyc;
import p000.jld;
import p000.l88;
import p000.lce;
import p000.m96;
import p000.meb;
import p000.mt0;
import p000.o58;
import p000.o78;
import p000.p6j;
import p000.pc3;
import p000.qce;
import p000.qmb;
import p000.u3a;
import p000.y07;
import p000.yab;
import p000.ymb;
import p000.z28;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lone/me/settings/ayumax/AyuMaxSettingsScreen;", "Lone/me/sdk/arch/Widget;", "Ldu3;", "<init>", "()V", "settings-ayumax_release"}, k = 1, mv = {2, 2, 0}, xi = 48)

public final class AyuMaxSettingsScreen extends Widget implements du3 {
    public static final /* synthetic */ z28[] X;
    public final jld Y;
    public final c2f Z;
    public final aji a;
    public final es7 b;
    public final o58 c;
    public final jld d;
    public final jld o;
    public final jld t0;

    static {
        iyc iycVar = new iyc(AyuMaxSettingsScreen.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0);
        ctd.a.getClass();
        X = new z28[]{iycVar};
    }

    public AyuMaxSettingsScreen() {
        super(null, 0, 3, null);
        this.a = new aji(lce.SETTINGS_AYUMAX);
        this.b = es7.f;
        this.c = createViewModelLazy(p000.f3f.class, new hlc(25, new p000.j2f(this, 0)));
        this.d = viewBinding(p000.kib.t);
        c2f c2fVar = new c2f(new p000.odb(this), ((yab) p000.d2f.a.getAccessor().c(78)).a());
        this.Z = c2fVar;
        this.o = viewBinding(p000.kib.u);
        this.t0 = viewBinding(p000.kib.v);
        gu0.x(new m96(z0().A0, new dda(2, c2fVar, c2f.class, "submitList", "submitList(Ljava/util/List;)V", 4, 12), 1), getLifecycleScope());
    }

    public final RecyclerView A0() {
        return (RecyclerView) this.d.E(this, X[0]);
    }

    public final p000.f3f z0() {
        return (p000.f3f) this.c.getValue();
    }

    @Override // p000.du3
    public final void g(int i, Bundle bundle) {
        p000.f3f f3fVar = z0();
        if (i == 999) {
            boolean currentValue = f3fVar.w().g.getBoolean("GHOST_MODE_ENABLED", false);
            f3fVar.w().g.edit().putBoolean("GHOST_MODE_ENABLED", !currentValue).apply();
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final es7 getB() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    public final qce getK0() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget, p000.a94
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        ymb ymbVar = new ymb(linearLayout.getContext(), 6);
        ymbVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        ymbVar.setTitle("ayuMAX");
        ymbVar.setForm(qmb.Compact);
        ymbVar.setLeftActions(new gmb(new y07(21, this)));
        linearLayout.addView(ymbVar);
        RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
        recyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.Z);
        recyclerView.j(new dke(pc3.t0.p(recyclerView), new p000.gg7(26, this), null, null, 28));
        recyclerView.j(new u3a(pc3.t0.p(recyclerView)));
        linearLayout.addView(recyclerView);
        return linearLayout;
    }
}
