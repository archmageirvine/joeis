package irvine.oeis.prime;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Decade indices selected by the prime residues in the decade.
 * @author Gregory Morse
 */
public abstract class PrimeDecadePattern extends Sequence1 {

  private static final int[] FINAL_DIGITS = {1, 3, 7, 9};
  private final Fast mPrime = new Fast();
  private long mBase = -10;

  /**
   * Return the mask of primes in the decade.
   * @param base first integer in the decade
   * @return bit mask with one bit for each prime final digit
   */
  protected int pattern(final long base) {
    int mask = base == 0 ? (1 << 2) | (1 << 5) : 0;
    for (final int digit : FINAL_DIGITS) {
      if (mPrime.isPrime(base + digit)) {
        mask |= 1 << digit;
      }
    }
    return mask;
  }

  /**
   * Decide whether to return the decade.
   * @param base first integer in the decade
   * @param mask mask of its prime final digits
   * @return true for an accepted decade
   */
  protected abstract boolean accept(long base, int mask);

  @Override
  public Z next() {
    do {
      mBase = Math.addExact(mBase, 10);
    } while (!accept(mBase, pattern(mBase)));
    return Z.valueOf(mBase / 10);
  }
}
