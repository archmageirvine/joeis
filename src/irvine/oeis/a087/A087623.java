package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087623 Square array A(n,k) = the cardinality of the set {x in [1,k-1] : gcd(x,k)=n}, read by rising antidiagonals.
 * @author Sean A. Irvine
 */
public class A087623 extends Sequence1 {

  private long mN = 0;
  private long mM = -1;

  private long t(final long n, final long k) {
    long cnt = 0;
    for (long x = 1; x < k; ++x) {
      if (Functions.GCD.l(x, k) == n) {
        ++cnt;
      }
    }
    return cnt;
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return Z.valueOf(t(mN - mM + 1, mM + 1));
  }
}
