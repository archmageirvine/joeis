package irvine.oeis.a402;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a005.A005101;

/**
 * A402359 a(n) is the number of subsets of the proper divisors of m(n) whose sum is divisible by m(n), where m = A005101.
 * @author Sean A. Irvine
 */
public class A402359 extends A005101 {

  @Override
  public Z next() {
    Z sum = Z.ONE;
    final long m = super.next().longValueExact();
    final long[] div = ZUtils.toLong(Jaguar.factor(m).divisorsSorted());
    final long lim = 1L << (div.length - 1); // -1 to exclude m from div
    for (int k = 2; k < div.length; ++k) {
      long cnt = 0;
      for (long s = (1L << k) - 1; s < lim; s = Functions.SWIZZLE.l(s)) {
        if (A402358.sum(div, s, m) == 0) {
          ++cnt;
        }
      }
      sum = sum.add(cnt);
    }
    return sum;
  }
}
