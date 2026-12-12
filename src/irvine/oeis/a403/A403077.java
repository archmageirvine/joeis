package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403077 Maximum number of divisors of k for n^2 &lt;= k &lt; (n+1)^2.
 * @author Sean A. Irvine
 */
public class A403077 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long max = 0;
    final long end = (mN + 1) * (mN + 1);
    for (long k = mN * mN; k < end; ++k) {
      max = Math.max(max, Functions.SIGMA0.l(k));
    }
    return Z.valueOf(max);
  }
}
