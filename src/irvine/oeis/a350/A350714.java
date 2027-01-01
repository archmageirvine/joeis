package irvine.oeis.a350;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A350714 Least positive integer m such that m^12*n = x^4 + y^3 + z^2 for some nonnegative integers x,y,z.
 * @author Gregory Morse
 */
public class A350714 extends Sequence0 {

  private final int mExponent;
  private int mN = -1;

  protected A350714(final int exponent) {
    mExponent = exponent;
  }

  /** Construct the sequence. */
  public A350714() {
    this(4);
  }

  @Override
  public Z next() {
    ++mN;
    for (long m = 1; ; ++m) {
      final long t = Z.valueOf(m).pow(mExponent == 4 ? 12 : 6).multiply(mN).longValueExact();
      for (long x = 0; ; ++x) {
        final long r = t - Z.valueOf(x).pow(mExponent).longValueExact();
        if (r < 0) {
          break;
        }
        for (long y = 0; Math.multiplyExact(y * y, y) <= r; ++y) {
          if (Predicates.SQUARE.is(r - y * y * y)) {
            return Z.valueOf(m);
          }
        }
      }
    }
  }
}
