/*
 * Decompiled with CFR 0.2.2 (FabricMC 7c48b8c4).
 * 
 * Could not load the following classes:
 *  axk
 *  ffs
 *  ffz
 *  fgc
 *  glz
 *  glz$a
 *  gmj
 */
import java.util.Optional;

public class gmb
implements glz {
    private final glz.a a;
    private final glz.a b = glz.a((ffs)new ffs(1536));
    private int c = 255;
    private int d = 255;
    private int e = 255;
    private int f = 255;

    public gmb(glz.a $$0) {
        this.a = $$0;
    }

    public ffz getBuffer(gmj $$0) {
        if ($$0.V()) {
            ffz $$1 = this.b.getBuffer($$0);
            return new a($$1, this.c, this.d, this.e, this.f);
        }
        ffz $$2 = this.a.getBuffer($$0);
        Optional $$3 = $$0.U();
        if ($$3.isPresent()) {
            ffz $$4 = this.b.getBuffer((gmj)$$3.get());
            a $$5 = new a($$4, this.c, this.d, this.e, this.f);
            return fgc.a((ffz)$$5, (ffz)$$2);
        }
        return $$2;
    }

    public void a(int $$0, int $$1, int $$2, int $$3) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
    }

    public void a() {
        this.b.b();
    }

    record a(ffz a, int b) implements ffz
    {
        public a(ffz $$0, int $$1, int $$2, int $$3, int $$4) {
            this($$0, axk.a((int)$$4, (int)$$1, (int)$$2, (int)$$3));
        }

        public ffz a(float $$0, float $$1, float $$2) {
            this.a.a($$0, $$1, $$2).a(this.b);
            return this;
        }

        public ffz a(int $$0, int $$1, int $$2, int $$3) {
            return this;
        }

        public ffz a(float $$0, float $$1) {
            this.a.a($$0, $$1);
            return this;
        }

        public ffz a(int $$0, int $$1) {
            return this;
        }

        public ffz b(int $$0, int $$1) {
            return this;
        }

        public ffz b(float $$0, float $$1, float $$2) {
            return this;
        }
    }
}
