package irvine.oeis.a403;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A403029 a(n) = largest value of |x - y| over all pairs of integers 1 &lt;= x,y &lt;= n-1 with x*y == 1 (mod n); equivalently, the maximal absolute difference between the two coordinates of a point of the modular hyperbola x*y == 1 (mod n).
 * @author Sean A. Irvine
 */
public class A403029 extends Sequence2 {

  private long mN = 1;

  @Override
  public Z next() {
    ++mN;
    long max = 0;
    for (long k = 1; k < mN; ++k) {
      if (Functions.GCD.l(k, mN) == 1) {
        max = Math.max(max, LongUtils.modInverse(k, mN) - k);
      }
    }
    return Z.valueOf(max);
  }
}
