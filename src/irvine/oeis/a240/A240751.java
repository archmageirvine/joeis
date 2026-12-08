package irvine.oeis.a240;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A240751 a(n) is the smallest k such that in the prime power factorization of k! there exists at least one exponent n.
 * @author Gregory Morse
 */
public class A240751 extends Sequence1 implements DirectSequence {

  private final Fast mPrimes = new Fast();
  private Z mN = Z.ZERO;
  private Z mPrime;

  private static long inverse(final long n, final long p) {
    long place = 1;
    long weight = 1;
    while (weight <= (n - 1) / p) {
      place *= p;
      weight = weight * p + 1;
    }
    long remaining = n;
    long quotient = 0;
    while (place != 0) {
      final long digit = remaining / weight;
      if (digit >= p) {
        return -1;
      }
      remaining %= weight;
      quotient += digit * place;
      place /= p;
      weight /= p;
    }
    return p * quotient;
  }

  private static Z inverse(final Z n, final Z p) {
    Z place = Z.ONE;
    Z weight = Z.ONE;
    final Z limit = n.subtract(1).divide(p);
    while (weight.compareTo(limit) <= 0) {
      place = place.multiply(p);
      weight = weight.multiply(p).add(1);
    }
    Z remaining = n;
    Z quotient = Z.ZERO;
    while (!place.isZero()) {
      final Z[] division = remaining.divideAndRemainder(weight);
      if (division[0].compareTo(p) >= 0) {
        return null;
      }
      quotient = quotient.add(division[0].multiply(place));
      remaining = division[1];
      place = place.divide(p);
      weight = weight.divide(p);
    }
    return p.multiply(quotient);
  }

  private Z[] hit(final Z n) {
    // At k = p*m the valuation is m + floor(m/p) + floor(m/p^2) + ... .
    // A digit at place p^j has weight 1 + p + ... + p^j, exceeding the
    // maximal contribution of all lower digits. Thus greedy inversion is exact.
    // Valuations at fixed k decrease with p, so the first prime that attains
    // n gives the smallest k. A prime greater than n always attains it.
    if (n.bitLength() <= 30) {
      final long e = n.longValueExact();
      for (long p = 2; ; p = mPrimes.nextPrime(p)) {
        final long k = inverse(e, p);
        if (k >= 0) {
          return new Z[] {Z.valueOf(k), Z.valueOf(p)};
        }
      }
    }
    for (Z p = Z.TWO; ; p = mPrimes.nextPrime(p)) {
      final Z k = inverse(n, p);
      if (k != null) {
        return new Z[] {k, p};
      }
    }
  }

  /**
   * Return the prime responsible for the last emitted value.
   * @return the least prime occurring with the requested exponent
   */
  public Z exponentPrime() {
    return mPrime;
  }

  @Override
  public Z a(final Z n) {
    return hit(n)[0];
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    final Z[] hit = hit(mN);
    mPrime = hit[1];
    return hit[0];
  }
}
