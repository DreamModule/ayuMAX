package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import org.apache.http.HttpStatus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.tamtam.android.prefs.PmsKey;


public final class SettingsPreferences extends PreferencesBase implements gre {
    public final gr5 configProvider;
    public final bt lock;
    public final LazyImpl accountLazy;
    public final LazyImpl authLazy;
    public final eyd analyticsLazy;
    public final eyd crashReporterLazy;
    public final CopyOnWriteArraySet listeners;
    public final nee changeNotifier;

    public SettingsPreferences(Context context, m16 preferencesFactory, gr5 configProvider) {
        super(context, "settings.prefs", preferencesFactory);
        this.configProvider = configProvider;
        this.lock = new bt(1);
        this.accountLazy = new LazyImpl(new xx5(this, 1));
        this.authLazy = new LazyImpl(new xx5(this, 2));
        this.analyticsLazy = new eyd(new xx5(this, 3));
        this.crashReporterLazy = new eyd(new f8b(context, 28));
        this.listeners = new CopyOnWriteArraySet();
        this.changeNotifier = new nee(1, this);
    }

    public final boolean j(Enum r2, boolean z) {
        return this.g.getBoolean(r2.name(), z);
    }

    public final List k(PmsKey pmsKey) {
        JSONArray jSONArray = null;
        String string = this.g.getString(pmsKey.name(), null);
        if (string != null) {
            try {
                jSONArray = new JSONArray(string);
            } catch (JSONException unused) {
            }
        }
        if (jSONArray == null) {
            return EmptyList.a;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                arrayList.add(Integer.valueOf(jSONArray.getInt(i)));
            } catch (Throwable unused2) {
            }
        }
        return arrayList;
    }

    public final String l() {
        return p(PmsKey.f90invitelink, "https://max.ru");
    }

    public final long m(Enum r4, long j) {
        Number numberValueOf;
        r58 r58Var = this.g;
        try {
            numberValueOf = Long.valueOf(r58Var.getLong(r4.name(), j));
        } catch (ClassCastException unused) {
            numberValueOf = Integer.valueOf(r58Var.getInt(r4.name(), (int) j));
        }
        return numberValueOf.longValue();
    }

    public final xx6 n() {
        JSONObject jSONObjectD = d(PmsKey.f212ymap);
        if (jSONObjectD == null || jSONObjectD.length() == 0) {
            return null;
        }
        String strOptString = jSONObjectD.optString("tile");
        String strOptString2 = jSONObjectD.optString("geocoder");
        String strOptString3 = jSONObjectD.optString("static");
        String strOptString4 = jSONObjectD.optString("logoLight");
        String strOptString5 = jSONObjectD.optString("logoDark");
        boolean z = (strOptString4 == null || strOptString4.length() == 0) && (strOptString5 == null || strOptString5.length() == 0);
        if ((strOptString == null || strOptString.length() == 0) && ((strOptString2 == null || strOptString2.length() == 0) && ((strOptString3 == null || strOptString3.length() == 0) && z))) {
            return null;
        }
        xx6 xx6Var = new xx6();
        xx6Var.b = strOptString;
        xx6Var.a = strOptString2;
        xx6Var.c = strOptString3;
        xx6Var.d = strOptString4;
        xx6Var.e = strOptString5;
        return xx6Var;
    }

    public final int o() {
        return (int) m(PmsKey.f101maxdescriptionlength, HttpStatus.SC_BAD_REQUEST);
    }

    public final String p(PmsKey pmsKey, String str) {
        String strT = t(pmsKey, str);
        if (strT != null) {
            return strT;
        }
        throw new IllegalArgumentException(("got null string value for " + pmsKey).toString());
    }

    public final List q(PmsKey pmsKey, List list) {
        List listE = e(pmsKey.name(), list);
        if (listE != null) {
            return listE;
        }
        throw new IllegalArgumentException(("got null stringlist value for " + pmsKey).toString());
    }

    public final int r() {
        return (int) (this.g.getFloat(PmsKey.f82imagequality.name(), 0.8f) * 100);
    }

    public final boolean s() {
        return j(PmsKey.f62draftssyncenabled, false);
    }

    public final String t(Enum r2, String str) {
        return this.g.getString(r2.name(), str);
    }

    public final boolean isGhostModeEnabled() {
        return this.g.getBoolean("GHOST_MODE_ENABLED", false);
    }

    public final void setGhostModeEnabled(boolean enabled) {
        f("GHOST_MODE_ENABLED", enabled);
    }
}