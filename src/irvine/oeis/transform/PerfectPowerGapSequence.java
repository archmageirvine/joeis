package irvine.oeis.transform;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001597;

/**
 * Statistics and selections of consecutive perfect powers.
 * @author Gregory Morse
 */
public class PerfectPowerGapSequence extends Sequence1 {

  /** A projection or filter on adjacent powers. */
  protected enum Mode {
    /** Left endpoint of a gap containing no prime. */
    LEFT_ZERO,
    /** Index of a gap containing no prime. */
    INDEX_ZERO,
    /** Left endpoint of a gap containing one prime. */
    LEFT_ONE,
    /** Right endpoint of a gap containing one prime. */
    RIGHT_ONE,
    /** Index of a gap containing one prime. */
    INDEX_ONE,
    /** Left endpoint of a gap containing primes. */
    LEFT_POSITIVE,
    /** Number of primes in each positive gap. */
    POSITIVE_COUNT,
    /** Number of composite numbers in each gap. */
    COMPOSITE_COUNT,
    /** Distinct counts of primes not exceeding successive powers. */
    PRIME_INDEX,
    /** Left endpoint when the parity changes. */
    PARITY_CHANGE,
    /** Odd endpoint difference, with no intervening power. */
    ODD_DIFFERENCE,
    /** Even endpoint difference, with no intervening power. */
    EVEN_DIFFERENCE
  }

  private final A001597 mPowers = new A001597();
  private final Fast mPrime = new Fast();
  private final Mode mMode;
  private Z mRight = Z.ONE;
  private long mIndex = 0;
  private Z mCount = Z.ZERO;

  /**
   * Construct the sequence.
   * @param mode projection or filter on the gap
   */
  protected PerfectPowerGapSequence(final Mode mode) {
    mMode = mode;
    mPowers.next();
  }

  private long countPrimes(final Z left, final Z right, final long limit) {
    Z p = left;
    long count = 0;
    while (count < limit && (p = mPrime.nextPrime(p)).compareTo(right) < 0) {
      ++count;
    }
    return count;
  }

  @Override
  public Z next() {
    if (mIndex == 0 && mMode == Mode.PRIME_INDEX) {
      mIndex = 1;
      return Z.ZERO;
    }
    while (true) {
      final Z left = mRight;
      mRight = mPowers.next();
      final long index = ++mIndex;
      switch (mMode) {
        case LEFT_ZERO:
        case INDEX_ZERO:
          if (countPrimes(left, mRight, 1) == 0) {
            return mMode == Mode.LEFT_ZERO ? left : Z.valueOf(index);
          }
          break;
        case LEFT_ONE:
        case RIGHT_ONE:
        case INDEX_ONE:
          if (countPrimes(left, mRight, 2) == 1) {
            return mMode == Mode.INDEX_ONE ? Z.valueOf(index) : mMode == Mode.LEFT_ONE ? left : mRight;
          }
          break;
        case LEFT_POSITIVE:
          if (countPrimes(left, mRight, 1) > 0) {
            return left;
          }
          break;
        case POSITIVE_COUNT:
        case PRIME_INDEX:
          final long count = countPrimes(left, mRight, Long.MAX_VALUE);
          if (count != 0) {
            if (mMode == Mode.POSITIVE_COUNT) {
              return Z.valueOf(count);
            }
            mCount = mCount.add(count);
            return mCount;
          }
          break;
        case COMPOSITE_COUNT:
          return mRight.subtract(left).subtract(1).subtract(countPrimes(left, mRight, Long.MAX_VALUE));
        case PARITY_CHANGE:
          if (left.isOdd() != mRight.isOdd()) {
            return left;
          }
          break;
        default:
          final boolean odd = mMode == Mode.ODD_DIFFERENCE;
          if (left.isOdd() == odd && mRight.isOdd() == odd) {
            return mRight.subtract(left);
          }
          break;
      }
    }
  }
}
