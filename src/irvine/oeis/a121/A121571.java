package irvine.oeis.a121;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A121571 Largest number that is not the sum of n-th powers of distinct primes.
 * @author Georg Fischer
 */
public class A121571 extends LambdaSequence {

  // Check consecutive prime powers through the start of Dusart's bound
  // (arXiv:1002.0442, Proposition 6.8). Beyond 400000 the prime ratio
  // is below 1.001, and even its 30th power is less than 2.
  private static boolean doublesAtMost(final Fast primes, long p, final int n) {
    Z power = Z.valueOf(p).pow(n);
    while (p < 400000) {
      p = primes.nextPrime(p);
      final Z next = Z.valueOf(p).pow(n);
      if (next.compareTo(power.multiply2()) > 0) {
        return false;
      }
      power = next;
    }
    return true;
  }

  /**
   * Return the finite complement of the subset sums as a bit mask.
   * @param n exponent
   * @return bit k set exactly when k is not representable
   */
  public static Z gaps(final int n) {
    if (n < 1 || n > 30) {
      throw new UnsupportedOperationException("Prime powers must fit in a bit index");
    }
    final Fast primes = new Fast();
    Z sums = Z.ONE;
    for (long p = 2; ; p = primes.nextPrime(p)) {
      final int part = Z.valueOf(p).pow(n).intValueExact();
      final int limit = Math.multiplyExact(3, part);
      sums = sums.or(sums.shiftLeft(part));
      if (sums.bitLength() >= limit) {
        // As in A001422, a covered interval [part, 3*part) overlaps or
        // meets its translate by the next part, and the argument repeats.
        final Z missing = Z.ONE.shiftLeft(limit).subtract(1).andNot(sums);
        if (missing.bitLength() <= part && doublesAtMost(primes, p, n)) {
          return missing;
        }
      }
    }
  }

  /** Construct the sequence. */
  public A121571() {
    super(1, n -> Z.valueOf(gaps(Math.toIntExact(n)).bitLength() - 1));
  }
}
