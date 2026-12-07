package irvine.oeis.a402;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402744 Sum of all positive integers m for which the sum of the decimal digits of m^n equals m + n.
 * @author Sean A. Irvine
 */
public class A402744 extends Sequence1 {

  private long mN = 0;

  /**
   * Compute a^k modulo 9.
   * @param a base
   * @param k exponent
   * @return residue modulo 9
   */
  private long powMod9(final long a, final long k) {
    long v = 1;
    for (long j = 0; j < k; ++j) {
      v = (v * a) % 9;
    }
    return v;
  }

  @Override
  public Z next() {
    ++mN;
    long d = 1;
    while (LongUtils.pow(10, d - 1) <= mN * (9 * d - 1)) {
      ++d;
    }
    final long limit = mN * (9 * (d - 1) - 1);
    Z total = Z.ZERO;
    for (int r = 0; r < 9; ++r) {
      if ((powMod9(r, mN) - r - mN) % 9 == 0) {
        for (long m = r == 0 ? 9 : r; m <= limit; m += 9) {
          if (Functions.DIGIT_SUM.l(Z.valueOf(m).pow(mN)) == m + mN) {
            total = total.add(m);
          }
        }
      }
    }
    return total;
  }
}
