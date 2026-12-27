package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A306424 Numbers k such that the base-b expansion of k for each b = 3..k-1 never contains more than two distinct digits.
 * @author Gregory Morse
 */
public class A306424 extends Sequence1 {

  private long mN = 0;

  private static boolean accepted(final long n) {
    for (long b = 3; b <= n / b; ++b) {
      if (Functions.DISTINCT_DIGIT_COUNT.i(b, n) > 2) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    // For floor(sqrt(n)) >= 17, one of that base and the three preceding
    // bases gives three distinct digits (see the proof linked by OEIS).
    while (++mN < 289) {
      if (accepted(mN)) {
        return Z.valueOf(mN);
      }
    }
    return null;
  }
}
