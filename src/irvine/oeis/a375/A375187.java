package irvine.oeis.a375;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a115.A115627;

/**
 * A375187 Number of unitary square divisors of n!.
 * @author Gregory Morse
 */
public class A375187 extends Sequence0 {

  private final Fast mPrime = new Fast();
  private long mN = -1;

  protected Z result(final Z unitary, final Z total) {
    return unitary;
  }

  @Override
  public Z next() {
    ++mN;
    int even = 0;
    Z total = Z.ONE;
    for (long p = 2; p <= mN; p = mPrime.nextPrime(p)) {
      final long e = A115627.valuation(mN, p);
      if ((e & 1) == 0) {
        ++even;
      }
      total = total.multiply(1 + e / 2);
    }
    return result(Z.ONE.shiftLeft(even), total);
  }
}
