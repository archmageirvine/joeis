package irvine.oeis.a262;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A262006 G.f. satisfies: A(x) = 1+x + x*Sum_{n=-oo..+oo} x^n*A(x)^n * (A(x)^n - x^n)^n.
 * @author Gregory Morse
 */
public class A262006 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Z> mA = new ArrayList<>(List.of(Z.ONE, Z.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    if (mN >= 2) {
      final Series<Z> f = RING.create(mA);
      Z c = Z.ZERO;
      for (int k = 1; k < mN; ++k) {
        final Series<Z> h = RING.subtract(RING.pow(f, k), RING.monomial(k));
        c = c.add(RING.pow(RING.multiply(f, h), k).coeff(mN - 1 - k));
        final long d = (long) k * (k - 1);
        if (d < mN) {
          final Series<Z> t = RING.divide(RING.pow(f, d), RING.pow(RING.negate(h), k));
          c = c.add(t.coeff(mN - 1 - d));
        }
      }
      mA.add(c);
    }
    return mA.get(mN);
  }
}
