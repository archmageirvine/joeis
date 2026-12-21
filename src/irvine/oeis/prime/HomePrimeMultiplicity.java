package irvine.oeis.prime;

import java.util.function.IntPredicate;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Primes selected by the number of starting values having that home prime.
 * @author Gregory Morse
 */
public class HomePrimeMultiplicity extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final IntPredicate mAccept;
  private long mP = 1;

  /**
   * Construct the sequence.
   * @param accept condition on the multiplicity
   */
  public HomePrimeMultiplicity(final IntPredicate accept) {
    mAccept = accept;
  }

  // Split into nondecreasing primes. Each split gives a unique predecessor
  // strictly smaller than the concatenation, so there is no iteration cutoff.
  private static int count(final Fast prime, final String s, final long min, final long product) {
    if (s.charAt(0) == '0') {
      return 0;
    }
    int total = product == 1 ? 1 : 0;
    if (product != 1) {
      final long last = Long.parseLong(s);
      if (last >= min && prime.isPrime(last)) {
        total += count(prime, Long.toString(product * last), 2, 1);
      }
    }
    for (int k = 1; 2 * k <= s.length(); ++k) {
      final long p = Long.parseLong(s.substring(0, k));
      if (p >= min && prime.isPrime(p)) {
        total += count(prime, s.substring(k), p, product * p);
      }
    }
    return total;
  }

  /**
   * Count starting values, including the prime itself.
   * @param prime primality tester
   * @param p home prime
   * @return multiplicity
   */
  public static int multiplicity(final Fast prime, final long p) {
    return count(prime, Long.toString(p), 2, 1);
  }

  @Override
  public Z next() {
    do {
      mP = mPrime.nextPrime(mP);
    } while (!mAccept.test(multiplicity(mPrime, mP)));
    return Z.valueOf(mP);
  }
}
