package irvine.oeis.a049;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A049986 a(n) is the number of arithmetic progressions of 4 or more positive integers, strictly increasing with sum n.
 * @author Sean A. Irvine
 */
public class A049986 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (int k = 4; Functions.TRIANGULAR.i(k) <= mN; ++k) {
      // The denominator factors as (1-x^k)(1-x^T(k-1)).
      final int t = Functions.TRIANGULAR.i(k - 1);
      for (int r = mN - t - k; r >= 0; r -= t) {
        if (r % k == 0) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
