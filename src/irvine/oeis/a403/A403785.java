package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403785 Array read by ascending antidiagonals: A(n,k) = phi^k(prime(n)^k), where phi = A000010 is the Euler totient function, and phi^k denotes phi applied k times with k &gt;= 0.
 * @author Sean A. Irvine
 */
public class A403785 extends Sequence1 {

  private long mN = 0;
  private long mM = -1;

  protected Z t(final long n, final long m) {
    Z t = Functions.PRIME.z(n).pow(m);
    for (long k = 0; k < m; ++k) {
      t = Functions.PHI.z(t);
    }
    return t;
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mN - mM + 1, mM);
  }
}
