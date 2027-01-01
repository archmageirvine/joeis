package irvine.oeis.a375;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a115.A115627;

/**
 * A375636 The number of infinitary divisors of n! that are factorials.
 * @author Gregory Morse
 */
public class A375636 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mN = 0;

  private boolean isInfinitary(final long m) {
    for (long p = 2; p <= m; p = mPrime.nextPrime(p)) {
      if ((A115627.valuation(m, p) & ~A115627.valuation(mN, p)) != 0) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    ++mN;
    long count = 1;
    for (long k = 2; k <= mN; ++k) {
      if (isInfinitary(k)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
