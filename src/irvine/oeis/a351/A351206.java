package irvine.oeis.a351;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A351206 Least positive integer m such that n = x^4 + (y^4 + z^4 + 7*w^2)/m^4 for some nonnegative integers x,y,z,w with y &lt;= z.
 * @author Gregory Morse
 */
public class A351206 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    for (long m = 1; ; ++m) {
      final long scale = Z.valueOf(m).pow(4).longValueExact();
      for (long x = 0; x * x * x * x <= mN; ++x) {
        final long t = Math.multiplyExact(scale, mN - x * x * x * x);
        for (long y = 0; y * y * y * y <= t / 2; ++y) {
          final long r = t - y * y * y * y;
          for (long z = y; Math.multiplyExact(z * z, z * z) <= r; ++z) {
            final long v = r - z * z * z * z;
            if (v % 7 == 0 && Predicates.SQUARE.is(v / 7)) {
              return Z.valueOf(m);
            }
          }
        }
      }
    }
  }
}
