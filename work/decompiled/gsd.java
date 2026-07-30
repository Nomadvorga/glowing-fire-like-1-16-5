/*
 * Decompiled with CFR 0.2.2 (FabricMC 7c48b8c4).
 * 
 * Could not load the following classes:
 *  akv
 *  ard
 *  aup
 *  auq
 *  axk
 *  ayz
 *  bum
 *  but
 *  bvi
 *  cjt
 *  cjw
 *  com.google.common.collect.ImmutableMap
 *  coy
 *  dfo
 *  dgj
 *  dgl
 *  dgm
 *  dpy
 *  dwy
 *  dyt
 *  eat
 *  faw
 *  fbb
 *  fbv
 *  ffv
 *  ffv$a
 *  ffz
 *  fks
 *  flk
 *  flo
 *  fod
 *  gfa
 *  gku
 *  glt
 *  glx
 *  gly
 *  glz
 *  gmj
 *  gmt
 *  gmu
 *  gnd
 *  gpr
 *  gqa
 *  gse
 *  gsf$a
 *  gsg
 *  gtd
 *  gyl
 *  hbn
 *  hej
 *  het
 *  hev
 *  hfv$a
 *  hgy
 *  hhd
 *  hje
 *  javax.annotation.Nullable
 *  ji
 *  ji$a
 *  o
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  p
 *  z
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class gsd
implements auq {
    private static final gmj e = gmj.o((akv)akv.b((String)"textures/misc/shadow.png"));
    private static final float f = 32.0f;
    private static final float g = 0.5f;
    private Map<but<?>, gse<?, ?>> h = ImmutableMap.of();
    private Map<hfv.a, gse<? extends coy, ?>> i = Map.of();
    public final hev a;
    private dgj j;
    public fks b;
    private Quaternionf k;
    public bum c;
    private final hbn l;
    private final gly m;
    private final gnd n;
    private final glt o;
    private final fod p;
    public final flo d;
    private final Supplier<gfa> q;
    private final hgy r;
    private boolean s = true;
    private boolean t;

    public <E extends bum> int a(E $$0, float $$1) {
        return this.a($$0).a($$0, $$1);
    }

    public gsd(flk $$0, hev $$1, hbn $$2, gtd $$3, gly $$4, gnd $$5, fod $$6, flo $$7, Supplier<gfa> $$8, hgy $$9) {
        this.a = $$1;
        this.l = $$2;
        this.m = $$4;
        this.o = new glt($$0, this, $$3, $$2);
        this.n = $$5;
        this.p = $$6;
        this.d = $$7;
        this.q = $$8;
        this.r = $$9;
    }

    public <T extends bum> gse<? super T, ?> a(T $$0) {
        if ($$0 instanceof gku) {
            gku $$1 = (gku)$$0;
            hfv.a $$2 = $$1.d().e();
            gse<? extends coy, ?> $$3 = this.i.get($$2);
            if ($$3 != null) {
                return $$3;
            }
            return this.i.get(hfv.a.b);
        }
        return this.h.get($$0.aq());
    }

    public void a(dgj $$0, fks $$1, bum $$2) {
        this.j = $$0;
        this.b = $$1;
        this.k = $$1.f();
        this.c = $$2;
    }

    public void a(Quaternionf $$0) {
        this.k = $$0;
    }

    public void a(boolean $$0) {
        this.s = $$0;
    }

    public void b(boolean $$0) {
        this.t = $$0;
    }

    public boolean a() {
        return this.t;
    }

    public <E extends bum> boolean a(E $$0, gpr $$1, double $$2, double $$3, double $$4) {
        gse<E, ?> $$5 = this.a($$0);
        return $$5.a($$0, $$1, $$2, $$3, $$4);
    }

    public <E extends bum> void a(E $$0, double $$1, double $$2, double $$3, float $$4, ffv $$5, glz $$6, int $$7) {
        gse<E, ?> $$8 = this.a($$0);
        this.a($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8);
    }

    private <E extends bum, S extends gyl> void a(E $$0, double $$1, double $$2, double $$3, float $$4, ffv $$5, glz $$6, int $$7, gse<? super E, S> $$8) {
        try {
            double $$15;
            float $$16;
            float $$14;
            gyl $$9 = $$8.b($$0, $$4);
            fbb $$10 = $$8.a($$9);
            double $$11 = $$1 + $$10.a();
            double $$12 = $$2 + $$10.b();
            double $$13 = $$3 + $$10.c();
            $$5.a();
            $$5.a($$11, $$12, $$13);
            $$8.a($$9, $$5, $$6, $$7);
            if ($$9.B) {
                this.a($$5, $$6, $$9, ayz.a((Vector3f)ayz.h, (Quaternionf)this.k, (Quaternionf)new Quaternionf()));
            }
            if ($$0 instanceof coy) {
                $$5.a(-$$10.a(), -$$10.b(), -$$10.c());
            }
            if (((Boolean)this.d.R().c()).booleanValue() && this.s && !$$9.z && ($$14 = $$8.c($$9)) > 0.0f && ($$16 = (float)((1.0 - ($$15 = $$9.y) / 256.0) * (double)$$8.b($$9))) > 0.0f) {
                gsd.a($$5, $$6, $$9, $$16, $$4, (dgm)this.j, Math.min($$14, 32.0f));
            }
            if (!($$0 instanceof coy)) {
                $$5.a(-$$10.a(), -$$10.b(), -$$10.c());
            }
            if (this.t && !$$9.z && !flk.Q().az()) {
                gsd.a($$5, $$6.getBuffer(gmj.y()), $$0, $$4, 1.0f, 1.0f, 1.0f);
            }
            $$5.b();
        } catch (Throwable $$17) {
            o $$18 = o.a((Throwable)$$17, (String)"Rendering entity in world");
            p $$19 = $$18.a("Entity being rendered");
            $$0.a($$19);
            p $$20 = $$18.a("Renderer details");
            $$20.a("Assigned renderer", $$8);
            $$20.a("Location", (Object)p.a((dgl)this.j, (double)$$1, (double)$$2, (double)$$3));
            $$20.a("Delta", (Object)Float.valueOf($$4));
            throw new z($$18);
        }
    }

    private static void a(ffv $$0, bum $$1, glz $$2) {
        bum $$3 = gsd.c($$1);
        if ($$3 == null) {
            gqa.a((ffv)$$0, (glz)$$2, (String)"Missing", (double)$$1.dA(), (double)($$1.cR().e + 1.5), (double)$$1.dG(), (int)-65536);
            return;
        }
        $$0.a();
        $$0.a($$3.dA() - $$1.dA(), $$3.dC() - $$1.dC(), $$3.dG() - $$1.dG());
        gsd.a($$0, $$2.getBuffer(gmj.y()), $$3, 1.0f, 0.0f, 1.0f, 0.0f);
        gmt.a((ffv)$$0, (ffz)$$2.getBuffer(gmj.y()), (Vector3f)new Vector3f(), (fbb)$$3.dy(), (int)-256);
        $$0.b();
    }

    @Nullable
    private static bum c(bum $$0) {
        ard $$2;
        hje $$1 = flk.Q().V();
        if ($$1 != null && ($$2 = $$1.a($$0.dV().ai())) != null) {
            return $$2.a($$0.ar());
        }
        return null;
    }

    private static void a(ffv $$0, ffz $$1, bum $$2, float $$3, float $$4, float $$5, float $$6) {
        bum $$16;
        faw $$7 = $$2.cR().d(-$$2.dA(), -$$2.dC(), -$$2.dG());
        gmt.a((ffv)$$0, (ffz)$$1, (faw)$$7, (float)$$4, (float)$$5, (float)$$6, (float)1.0f);
        if ($$2 instanceof cjw) {
            double $$8 = -ayz.d((double)$$3, (double)$$2.aa, (double)$$2.dA());
            double $$9 = -ayz.d((double)$$3, (double)$$2.ab, (double)$$2.dC());
            double $$10 = -ayz.d((double)$$3, (double)$$2.ac, (double)$$2.dG());
            for (cjt $$11 : ((cjw)$$2).x()) {
                $$0.a();
                double $$12 = $$8 + ayz.d((double)$$3, (double)$$11.aa, (double)$$11.dA());
                double $$13 = $$9 + ayz.d((double)$$3, (double)$$11.ab, (double)$$11.dC());
                double $$14 = $$10 + ayz.d((double)$$3, (double)$$11.ac, (double)$$11.dG());
                $$0.a($$12, $$13, $$14);
                gmt.a((ffv)$$0, (ffz)$$1, (faw)$$11.cR().d(-$$11.dA(), -$$11.dC(), -$$11.dG()), (float)0.25f, (float)1.0f, (float)0.0f, (float)1.0f);
                $$0.b();
            }
        }
        if ($$2 instanceof bvi) {
            float $$15 = 0.01f;
            gmt.a((ffv)$$0, (ffz)$$1, (double)$$7.a, (double)($$2.cS() - 0.01f), (double)$$7.c, (double)$$7.d, (double)($$2.cS() + 0.01f), (double)$$7.f, (float)1.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        }
        if (($$16 = $$2.dk()) != null) {
            float $$17 = Math.min($$16.dq(), $$2.dq()) / 2.0f;
            float $$18 = 0.0625f;
            fbb $$19 = $$16.m($$2).d($$2.dt());
            gmt.a((ffv)$$0, (ffz)$$1, (double)($$19.d - (double)$$17), (double)$$19.e, (double)($$19.f - (double)$$17), (double)($$19.d + (double)$$17), (double)($$19.e + 0.0625), (double)($$19.f + (double)$$17), (float)1.0f, (float)1.0f, (float)0.0f, (float)1.0f);
        }
        gmt.a((ffv)$$0, (ffz)$$1, (Vector3f)new Vector3f(0.0f, $$2.cS(), 0.0f), (fbb)$$2.g($$3).c(2.0), (int)-16776961);
    }

    private void a(ffv $$0, glz $$1, gyl $$2, Quaternionf $$3) {
        het $$4 = hhd.a.c();
        het $$5 = hhd.b.c();
        $$0.a();
        float $$6 = $$2.v * 1.4f;
        $$0.b($$6, $$6, $$6);
        float $$7 = 0.5f;
        float $$8 = 0.0f;
        float $$9 = $$2.w / $$6;
        float $$10 = 0.0f;
        $$0.a($$3);
        $$0.a(0.0f, 0.0f, 0.3f - (float)((int)$$9) * 0.02f);
        float $$11 = 0.0f;
        int $$12 = 0;
        ffz $$13 = $$1.getBuffer(gmu.i());
        ffv.a $$14 = $$0.c();
        while ($$9 > 0.0f) {
            het $$15 = $$12 % 2 == 0 ? $$4 : $$5;
            float $$16 = $$15.c();
            float $$17 = $$15.g();
            float $$18 = $$15.d();
            float $$19 = $$15.h();
            if ($$12 / 2 % 2 == 0) {
                float $$20 = $$18;
                $$18 = $$16;
                $$16 = $$20;
            }
            gsd.a($$14, $$13, -$$7 - 0.0f, 0.0f - $$10, $$11, $$18, $$19);
            gsd.a($$14, $$13, $$7 - 0.0f, 0.0f - $$10, $$11, $$16, $$19);
            gsd.a($$14, $$13, $$7 - 0.0f, 1.4f - $$10, $$11, $$16, $$17);
            gsd.a($$14, $$13, -$$7 - 0.0f, 1.4f - $$10, $$11, $$18, $$17);
            $$9 -= 0.45f;
            $$10 -= 0.45f;
            $$7 *= 0.9f;
            $$11 -= 0.03f;
            ++$$12;
        }
        $$0.b();
    }

    private static void a(ffv.a $$0, ffz $$1, float $$2, float $$3, float $$4, float $$5, float $$6) {
        $$1.a($$0, $$2, $$3, $$4).a(-1).a($$5, $$6).a(0, 10).c(240).b($$0, 0.0f, 1.0f, 0.0f);
    }

    private static void a(ffv $$0, glz $$1, gyl $$2, float $$3, float $$4, dgm $$5, float $$6) {
        float $$7 = Math.min($$3 / 0.5f, $$6);
        int $$8 = ayz.a((double)($$2.r - (double)$$6));
        int $$9 = ayz.a((double)($$2.r + (double)$$6));
        int $$10 = ayz.a((double)($$2.s - (double)$$7));
        int $$11 = ayz.a((double)$$2.s);
        int $$12 = ayz.a((double)($$2.t - (double)$$6));
        int $$13 = ayz.a((double)($$2.t + (double)$$6));
        ffv.a $$14 = $$0.c();
        ffz $$15 = $$1.getBuffer(e);
        ji.a $$16 = new ji.a();
        for (int $$17 = $$12; $$17 <= $$13; ++$$17) {
            for (int $$18 = $$8; $$18 <= $$9; ++$$18) {
                $$16.d($$18, 0, $$17);
                dyt $$19 = $$5.y((ji)$$16);
                for (int $$20 = $$10; $$20 <= $$11; ++$$20) {
                    $$16.q($$20);
                    float $$21 = $$3 - (float)($$2.s - (double)$$16.v()) * 0.5f;
                    gsd.a($$14, $$15, $$19, $$5, (ji)$$16, $$2.r, $$2.s, $$2.t, $$6, $$21);
                }
            }
        }
    }

    private static void a(ffv.a $$0, ffz $$1, dyt $$2, dgm $$3, ji $$4, double $$5, double $$6, double $$7, float $$8, float $$9) {
        ji $$10 = $$4.e();
        dwy $$11 = $$2.a_($$10);
        if ($$11.o() == dpy.a || $$3.A($$4) <= 3) {
            return;
        }
        if (!$$11.m((dfo)$$2, $$10)) {
            return;
        }
        fbv $$12 = $$11.f((dfo)$$2, $$10);
        if ($$12.c()) {
            return;
        }
        float $$13 = glx.a((eat)$$3.G_(), (int)$$3.A($$4));
        float $$14 = $$9 * 0.5f * $$13;
        if ($$14 >= 0.0f) {
            if ($$14 > 1.0f) {
                $$14 = 1.0f;
            }
            int $$15 = axk.a((int)ayz.d((float)($$14 * 255.0f)), (int)255, (int)255, (int)255);
            faw $$16 = $$12.a();
            double $$17 = (double)$$4.u() + $$16.a;
            double $$18 = (double)$$4.u() + $$16.d;
            double $$19 = (double)$$4.v() + $$16.b;
            double $$20 = (double)$$4.w() + $$16.c;
            double $$21 = (double)$$4.w() + $$16.f;
            float $$22 = (float)($$17 - $$5);
            float $$23 = (float)($$18 - $$5);
            float $$24 = (float)($$19 - $$6);
            float $$25 = (float)($$20 - $$7);
            float $$26 = (float)($$21 - $$7);
            float $$27 = -$$22 / 2.0f / $$8 + 0.5f;
            float $$28 = -$$23 / 2.0f / $$8 + 0.5f;
            float $$29 = -$$25 / 2.0f / $$8 + 0.5f;
            float $$30 = -$$26 / 2.0f / $$8 + 0.5f;
            gsd.a($$0, $$1, $$15, $$22, $$24, $$25, $$27, $$29);
            gsd.a($$0, $$1, $$15, $$22, $$24, $$26, $$27, $$30);
            gsd.a($$0, $$1, $$15, $$23, $$24, $$26, $$28, $$30);
            gsd.a($$0, $$1, $$15, $$23, $$24, $$25, $$28, $$29);
        }
    }

    private static void a(ffv.a $$0, ffz $$1, int $$2, float $$3, float $$4, float $$5, float $$6, float $$7) {
        Vector3f $$8 = $$0.a().transformPosition($$3, $$4, $$5, new Vector3f());
        $$1.a($$8.x(), $$8.y(), $$8.z(), $$2, $$6, $$7, hej.d, 0xF000F0, 0.0f, 1.0f, 0.0f);
    }

    public void a(@Nullable dgj $$0) {
        this.j = $$0;
        if ($$0 == null) {
            this.b = null;
        }
    }

    public double b(bum $$0) {
        return this.b.b().g($$0.dt());
    }

    public double a(double $$0, double $$1, double $$2) {
        return this.b.b().c($$0, $$1, $$2);
    }

    public Quaternionf b() {
        return this.k;
    }

    public glt d() {
        return this.o;
    }

    public void a(aup $$0) {
        gsf.a $$1 = new gsf.a(this, this.l, this.m, this.n, $$0, this.q.get(), this.r, this.p);
        this.h = gsg.a((gsf.a)$$1);
        this.i = gsg.b((gsf.a)$$1);
    }
}
