package irvine.oeis.a278;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A278560 Numbers of the form x^2 + y^2 + z^2 with x + 3*y + 5*z a square, where x, y and z are nonnegative integers.
 * @author Gregory Morse
 */
public class A278560 extends Sequence1 {

  private int mN = -1;

  protected boolean accept(final long x, final long y, final long z) {
    return Predicates.SQUARE.is(x + 3 * y + 5 * z);
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      for (long x = 0; x * x <= mN; ++x) {
        for (long y = 0; x * x + y * y <= mN; ++y) {
          final long r = mN - x * x - y * y;
          final long z = Functions.SQRT.l(r);
          if (z * z == r && accept(x, y, z)) {
            return Z.valueOf(mN);
          }
        }
      }
    }
  }
}
