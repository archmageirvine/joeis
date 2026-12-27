package irvine.oeis.a004;

import irvine.math.function.Functions;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A004010 Theta series of 12-dimensional Coxeter-Todd lattice K_12.
 * @author Sean A. Irvine
 */
public class A004010 extends Sequence0 {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final Series<Z> mTheta;
  private long mN = -1;

  // Split theta3(q) theta3(q^3) into P(q^2) + q Q(q^2).
  private Series<Z> theta(final int parity) {
    return RING.cache(new AbstractInfiniteSeries<>() {
      @Override
      public Z coeff(final long n) {
        final long norm = 2 * n + parity;
        long count = 0;
        for (long y = 0; 3 * y * y <= norm; ++y) {
          final long r = norm - 3 * y * y;
          final long x = Functions.SQRT.l(r);
          if (x * x == r) {
            count += (x == 0 ? 1 : 2) * (y == 0 ? 1 : 2);
          }
        }
        return Z.valueOf(count);
      }
    });
  }

  {
    // p^3 + 45 p q^2 + 18 q^3, where p = P^2 and q = x Q^2.
    final Series<Z> p = RING.square(theta(0));
    final Series<Z> q = RING.shift(RING.square(theta(1)), 1);
    final Series<Z> t = RING.add(RING.multiply(p, Z.valueOf(45)), RING.multiply(q, Z.valueOf(18)));
    mTheta = RING.add(RING.pow(p, 3), RING.multiply(RING.square(q), t));
  }

  @Override
  public Z next() {
    return mTheta.coeff(++mN);
  }
}
