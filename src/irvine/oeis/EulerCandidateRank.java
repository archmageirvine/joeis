package irvine.oeis;

import irvine.factor.prime.Fast;
import irvine.factor.prime.PrimeOneModFourCount;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts the integers in Euler's necessary-condition sequence up to a bound.
 * @author Gregory Morse
 */
public final class EulerCandidateRank {

  private final PrimeOneModFourCount mPrimeCount = new PrimeOneModFourCount();
  private final Fast mPrimes = new Fast();

  private long firstPowers(final long n) {
    long count = 0;
    for (long r = 3; r <= Functions.SQRT.l(n / 5);) {
      final long q = n / (r * r);
      // Consecutive odd roots having the same quotient use one sieve query.
      final long length = (Functions.SQRT.l(n / q) - r) / 2 + 1;
      count += length * mPrimeCount.count(q);
      r += 2 * length;
    }
    return count;
  }

  private Z firstPowers(final Z n) {
    if (n.compareTo(Z.valueOf(9 * PrimeOneModFourCount.SIEVE_LIMIT)) <= 0) {
      return Z.valueOf(firstPowers(n.longValueExact()));
    }
    final Z upper = n.divide(5).sqrt();
    Z count = Z.ZERO;
    for (Z r = Z.THREE; r.compareTo(upper) <= 0;) {
      final Z q = n.divide(r.square());
      final Z length = n.divide(q).sqrt().subtract(r).divide2().add(1);
      count = count.add(length.multiply(mPrimeCount.count(q)));
      r = r.add(length.multiply2());
    }
    return count;
  }

  /**
   * Return the exact count.
   */
  public Z count(final Z n) {
    Z result = firstPowers(n);
    for (Z p = Z.FIVE; p.pow(3).compareTo(n) <= 0; p = mPrimes.nextPrime(p)) {
      if (p.mod(4) == 1) {
        // Remove first-power terms p*r^2 for which r=p*s, s odd.
        result = result.subtract(n.divide(p.pow(3)).sqrt().add(1).divide2());
        final Z step = p.pow(4);
        for (Z power = p.multiply(step); power.multiply(9).compareTo(n) <= 0; power = power.multiply(step)) {
          final Z upper = n.divide(power).sqrt();
          result = result.add(upper.add(1).divide2().subtract(1).subtract(upper.divide(p).add(1).divide2()));
        }
      }
    }
    return result;
  }
}
