package irvine.oeis.a402;

import java.util.LinkedList;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a005.A005101;

/**
 * A402358 Irregular triangle read by rows: T(n, k) is the number of k-element subsets of the proper divisors of m(n) whose sum is divisible by m(n), for 0 &lt;= k &lt; tau(m(n)), where m = A005101 and tau = A000005.
 * @author Sean A. Irvine
 */
public class A402358 extends A005101 {

  private final LinkedList<Long> mA = new LinkedList<>();

  private long sum(final long[] d, final long s, final long mod) {
    long sum = 0;
    int j = 0;
    for (long k = 1; k < s; k <<= 1, ++j) {
      if ((s & k) != 0) {
        sum += d[j];
        sum %= mod;
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    while (mA.isEmpty()) {
      final long m = super.next().longValueExact();
      final long[] div = ZUtils.toLong(Jaguar.factor(m).divisorsSorted());
      mA.add(1L); // k == 0
      mA.add(0L); // k == 1
      final long lim = 1L << (div.length - 1); // -1 to exclude m from div
      for (int k = 2; k < div.length; ++k) {
        long cnt = 0;
        for (long s = (1L << k) - 1; s < lim; s = Functions.SWIZZLE.l(s)) {
          if (sum(div, s, m) == 0) {
            ++cnt;
          }
        }
        mA.add(cnt);
      }
    }
    return Z.valueOf(mA.pollFirst());
  }
}
