package irvine.oeis;

import java.util.function.LongBinaryOperator;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;

/**
 * Filter positive integers by sums of divisors, with a short lookahead.
 * @author Gregory Morse
 */
public abstract class DivisorSumFilter extends Sequence1 {

  /** Divisor systems. */
  protected enum Type {
    /** All divisors. */
    ORDINARY,
    /** Exponents zero or maximal. */
    UNITARY,
    /** Exponents that are binary submasks of the maximal exponent. */
    INFINITARY,
    /** Positive exponents dividing the maximal exponent. */
    EXPONENTIAL,
    /** All exponents except the midpoint. */
    BIUNITARY
  }

  private static final int BLOCK = 1 << 15;
  private static final int LOOKAHEAD = 8;
  private final Type mType;
  private final int mStep;
  private final LongBinaryOperator mPrimePower;
  private SegmentedMultiplicativeSieve mSieve;
  private long mN;
  private int mIndex = BLOCK - 1;

  /**
   * Construct the filter.
   * @param type divisor system
   * @param step one for all integers, two for odd integers
   */
  protected DivisorSumFilter(final Type type, final int step) {
    mType = type;
    mPrimePower = type == Type.ORDINARY ? null : this::primePower;
    mStep = step;
    mN = 1 - step;
  }

  /**
   * Construct a filter with a custom multiplicative divisor sum.
   * @param primePower divisor sum on prime powers
   * @param step one for all integers, two for odd integers
   */
  protected DivisorSumFilter(final LongBinaryOperator primePower, final int step) {
    mType = null;
    mPrimePower = primePower;
    mStep = step;
    mN = 1 - step;
  }

  private long primePower(final long p, final long e) {
    if (e == 1) {
      return mType == Type.EXPONENTIAL ? p : p + 1;
    }
    long sum = mType == Type.EXPONENTIAL ? 0 : 1;
    long power = 1;
    for (long j = 1; j <= e; ++j) {
      power = Math.multiplyExact(power, p);
      if (j == e || (mType == Type.INFINITARY && (j & e) == j)
        || (mType == Type.EXPONENTIAL && e % j == 0) || (mType == Type.BIUNITARY && 2 * j != e)) {
        sum = Math.addExact(sum, power);
      }
    }
    return sum;
  }

  /**
   * Sum at a subsequent input.
   * @param delta number of steps ahead, at most eight
   * @return divisor sum
   */
  protected long sigma(final int delta) {
    return mSieve.value(mIndex + delta);
  }

  /**
   * Test a candidate.
   * @param n number
   * @param sum divisor sum
   * @return whether to include the number
   */
  protected abstract boolean accept(long n, long sum);

  @Override
  public Z next() {
    if (mSieve == null) {
      mSieve = mPrimePower == null ? SegmentedMultiplicativeSieve.sigma(BLOCK + LOOKAHEAD)
        : new SegmentedMultiplicativeSieve(BLOCK + LOOKAHEAD, mPrimePower);
    }
    do {
      mN = Math.addExact(mN, mStep);
      if (++mIndex == BLOCK) {
        mSieve.sieve(mN, mStep);
        mIndex = 0;
      }
    } while (!accept(mN, sigma(0)));
    return Z.valueOf(mN);
  }
}
