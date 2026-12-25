package irvine.oeis.transform;

import java.util.function.IntUnaryOperator;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Primes with a distinct prime reversal in a mixed radix whose first radix is two.
 * @author Gregory Morse
 */
public class MixedRadixEmirps extends Sequence1 {
  private final IntUnaryOperator mRadix;
  private final Fast mPrime = new Fast();
  private int[] mDigits = {0};

  /**
   * Construct the reversible mixed-radix prime search.
   * @param radix digit radix, indexed from zero at the right
   */
  public MixedRadixEmirps(final IntUnaryOperator radix) {
    mRadix = radix;
  }

  private void advance() {
    final int last = mDigits.length - 1;
    for (int k = last; k >= 0; --k) {
      // Digits must be legal at both their original and reversed positions.
      final int max = Math.min(mRadix.applyAsInt(k), mRadix.applyAsInt(last - k)) - 1;
      if (++mDigits[k] <= max) {
        return;
      }
      mDigits[k] = k == 0 || k == last ? 1 : 0;
    }
    mDigits = new int[mDigits.length + 1];
    mDigits[0] = 1;
    mDigits[mDigits.length - 1] = 1;
  }

  private Z value(final boolean reverse) {
    Z result = Z.ZERO;
    for (int k = 0; k < mDigits.length; ++k) {
      final int j = reverse ? mDigits.length - 1 - k : k;
      result = result.multiply(mRadix.applyAsInt(mDigits.length - 1 - k)).add(mDigits[j]);
    }
    return result;
  }

  private boolean isPrime(final Z n) {
    return n.bitLength() < Long.SIZE ? mPrime.isPrime(n.longValueExact()) : mPrime.isPrime(n);
  }

  @Override
  public Z next() {
    while (true) {
      // Both ends are one: a prime ending in zero can only be two,
      // which has no distinct prime reverse. The same applies in reverse.
      advance();
      final Z n = value(false);
      if (isPrime(n)) {
        final Z r = value(true);
        if (!r.equals(n) && isPrime(r)) {
          return n;
        }
      }
    }
  }
}
