package irvine.oeis.a352;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A352636 Number of ways to write n as a^2 + 3*b^2 + c^4 + 2*d^4 + a*b*c*d, where a,b,c,d are nonnegative integers.
 * @author Gregory Morse
 */
public class A352636 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (long c = 0; c * c * c * c <= mN; ++c) {
      for (long d = 0; c * c * c * c + 2 * d * d * d * d <= mN; ++d) {
        final long r = mN - c * c * c * c - 2 * d * d * d * d;
        for (long b = 0; 3 * b * b <= r; ++b) {
          // The nonnegative root in a is integral iff the discriminant is a square.
          final long t = b * c * d;
          if (Predicates.SQUARE.is(t * t + 4 * (r - 3 * b * b))) {
            ++count;
          }
        }
      }
    }
    return Z.valueOf(count);
  }
}
