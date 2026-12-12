package irvine.oeis.a344;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Reduced divisor-sum and Dedekind-psi ratios after primorial inflation.
 * @author Gregory Morse
 */
public class PrimorialInflationRatios extends Sequence1 {

  private final Fast mPrimes = new Fast();
  private final boolean mSigma;
  private long mN = 0;

  /**
   * Construct the ratio sequence.
   * @param sigma true for the reduced divisor sum, false for the reduced psi
   */
  protected PrimorialInflationRatios(final boolean sigma) {
    mSigma = sigma;
  }

  @Override
  public Z next() {
    final FactorSequence factors = Jaguar.factor(++mN);
    final Z[] primes = factors.toZArray();
    if (primes.length == 0) {
      return Z.ONE;
    }
    Arrays.sort(primes);
    int k = primes.length - 1;
    int e = 0;
    if (factors.getExponent(primes[k]) == 1) {
      // Where the inflated exponent is 1, sigma(p) and psi(p) both
      // equal p+1. Skip the entire prime interval with this exponent.
      if (--k < 0) {
        return Z.ONE;
      }
      e = 1;
    }
    Z sigma = Z.ONE;
    Z psi = Z.ONE;
    for (Z p = primes[k]; p.compareTo(Z.TWO) >= 0; p = mPrimes.prevPrime(p)) {
      // The exponent of p after inflation is the sum of the original
      // exponents at primes >= p.
      if (k >= 0 && p.equals(primes[k])) {
        e += factors.getExponent(primes[k--]);
      }
      final Z q = p.pow(e - 1);
      sigma = sigma.multiply(q.multiply(p).multiply(p).subtract(1).divide(p.subtract(1)));
      psi = psi.multiply(q.multiply(p.add(1)));
    }
    return (mSigma ? sigma : psi).divide(sigma.gcd(psi));
  }
}
