package irvine.oeis.a115;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A115627 Irregular triangle read by rows: T(n,k) = multiplicity of prime(k) as a divisor of n!.
 * @author Gregory Morse
 */
public class A115627 extends Sequence2 {

  private final Fast mPrime = new Fast();
  private long mN = 2;
  private long mP = 1;

  /**
   * Return the multiplicity of a prime in a factorial.
   * @param n factorial argument
   * @param p prime
   * @return exponent
   */
  public static long valuation(long n, final long p) {
    long v = 0;
    while ((n /= p) != 0) {
      v += n;
    }
    return v;
  }

  /**
   * Return the value for a given prime and exponent.
   * @param p prime
   * @param exponent exponent of the prime in the factorial
   * @return term
   */
  protected Z term(final long p, final long exponent) {
    return Z.valueOf(exponent);
  }

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    if (mP > mN) {
      ++mN;
      mP = 2;
    }
    return term(mP, valuation(mN, mP));
  }
}
