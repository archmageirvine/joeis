package irvine.oeis.a273;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A273294 Least nonnegative integer m such that there are nonnegative integers x,y,z,w for which x^2 + y^2 + z^2 + w^2 = n and x + 3*y + 5*z = m^2.
 * @author Gregory Morse
 */
public class A273294 extends Sequence0 {

  private int mN = -1;

  protected long score(final long x, final long m) {
    return m;
  }

  @Override
  public Z next() {
    ++mN;
    long best = Long.MAX_VALUE;
    for (long x = 0; x * x <= mN; ++x) {
      for (long y = 0; x * x + y * y <= mN; ++y) {
        final long r = mN - x * x - y * y;
        for (long z = 0; z * z <= r; ++z) {
          final long t = x + 3 * y + 5 * z;
          if (Predicates.SQUARE.is(t) && Predicates.SQUARE.is(r - z * z)) {
            best = Math.min(best, score(x, Functions.SQRT.l(t)));
            if (best == 0) {
              return Z.ZERO;
            }
          }
        }
      }
    }
    return best == Long.MAX_VALUE ? null : Z.valueOf(best);
  }
}
