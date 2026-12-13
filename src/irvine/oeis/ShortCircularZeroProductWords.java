package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts short circular words with zero sum and zero sum of adjacent products.
 * @author Gregory Morse
 */
public class ShortCircularZeroProductWords extends AbstractSequence {

  private final int mLength;
  private final long[] mEven;
  private final long[] mCoefficient;
  private final long[] mWeight;
  private final long mScale;
  private final long[] mEvents = new long[6];
  private final int[] mEventMultiplicity = new int[6];
  private final int[] mFree = new int[2];
  private int mN = 0;
  private Z mTotal = Z.ONE;
  private int mEventCount;
  private long mLo;
  private long mHi;
  private long mLowCoefficient;
  private long mDenominator;
  private long mSlope;
  private long mGcd;
  private long mModulus;
  private long mInverse;

  /**
   * Construct the counts of fixed-length words with letters in -n..n.
   * @param length length of the words, between 5 and 9
   */
  public ShortCircularZeroProductWords(final int length) {
    super(1);
    if (length < 5 || length > 9) {
      throw new IllegalArgumentException();
    }
    mLength = length;
    mEven = new long[(length + 1) / 2];
    mCoefficient = new long[length / 2];
    mWeight = new long[length + 1];
    Z scale = Z.ONE;
    for (int j = 1; j <= length; ++j) {
      scale = scale.lcm(Z.valueOf(j));
    }
    mScale = scale.longValueExact();
    for (int j = 1; j <= length; ++j) {
      mWeight[j] = mScale / j;
    }
  }

  private int maximum(final long x) {
    return Math.abs(x) == mN ? 1 : 0;
  }

  private boolean restrict(long x, long slope) {
    if (slope == 0) {
      return Math.abs(x) <= mN;
    }
    if (slope < 0) {
      x = -x;
      slope = -slope;
    }
    mLo = Math.max(mLo, -Math.floorDiv(mN + x, slope));
    mHi = Math.min(mHi, Math.floorDiv(mN - x, slope));
    return mLo <= mHi;
  }

  private void event(final long rhs, final long slope) {
    if (rhs % slope == 0) {
      final long t = rhs / slope;
      if (t >= mLo && t <= mHi) {
        int i = 0;
        while (i < mEventCount && mEvents[i] != t) {
          ++i;
        }
        if (i == mEventCount) {
          mEvents[mEventCount++] = t;
          mEventMultiplicity[i] = 0;
        }
        ++mEventMultiplicity[i];
      }
    }
  }

  private int events(final long x, final long slope) {
    if (slope == 0) {
      return maximum(x);
    }
    event(mN - x, slope);
    event(-mN - x, slope);
    return 0;
  }

  private long line(final long sum, final long product, final int maxima) {
    final long rhs = product - mLowCoefficient * sum;
    if (mCoefficient.length == 2) {
      if (rhs % mDenominator != 0) {
        return 0;
      }
      final long u = rhs / mDenominator;
      final long v = sum - u;
      return Math.abs(u) <= mN && Math.abs(v) <= mN ? mWeight[maxima + maximum(u) + maximum(v)] : 0;
    }
    if (rhs % mGcd != 0) {
      return 0;
    }
    // Let w be the free odd letter, solve the congruence for w,
    // and express all three remaining letters as affine functions.
    final long w = Math.floorMod(Math.floorMod(rhs / mGcd, mModulus) * mInverse, mModulus);
    final long u = (rhs - mSlope * w) / mDenominator;
    final long v = sum - w - u;
    final long slopeU = -mSlope / mGcd;
    final long slopeV = -mModulus - slopeU;
    mLo = Long.MIN_VALUE;
    mHi = Long.MAX_VALUE;
    if (!restrict(w, mModulus) || !restrict(u, slopeU) || !restrict(v, slopeV)) {
      return 0;
    }
    mEventCount = 0;
    final int base = maxima + events(w, mModulus) + events(u, slopeU) + events(v, slopeV);
    long count = (mHi - mLo + 1 - mEventCount) * mWeight[base];
    for (int i = 0; i < mEventCount; ++i) {
      count += mWeight[base + mEventMultiplicity[i]];
    }
    return count;
  }

  private static long boundedSum(final int digits, final int bound, final long sum) {
    if (digits == 0) {
      return sum == 0 ? 1 : 0;
    }
    final long target = sum + digits * (long) bound;
    if (target < 0 || target > 2L * digits * bound) {
      return 0;
    }
    long count = 0;
    for (int j = 0; j <= digits; ++j) {
      final long remaining = target - j * (2L * bound + 1);
      if (remaining < 0) {
        break;
      }
      final long v = Math.multiplyExact(Functions.BINOMIAL.l(digits, j), Functions.BINOMIAL.l(remaining + digits - 1, digits - 1));
      count = (j & 1) == 0 ? Math.addExact(count, v) : Math.subtractExact(count, v);
    }
    return count;
  }

  private long sameCoefficient(final long sum, final long product, final int maxima) {
    if (product != sum * mCoefficient[0]) {
      return 0;
    }
    long count = 0;
    final int digits = mCoefficient.length;
    for (int up = 0; up <= digits; ++up) {
      for (int down = 0; up + down <= digits; ++down) {
        final long ways = boundedSum(digits - up - down, mN - 1, sum - (long) (up - down) * mN);
        final long positions = Functions.BINOMIAL.l(digits, up) * Functions.BINOMIAL.l(digits - up, down);
        count = Math.addExact(count, Math.multiplyExact(ways, positions * mWeight[maxima + up + down]));
      }
    }
    return count;
  }

  private long oddLetters(final long sum, final long product, final int maxima) {
    int lo = 0;
    int hi = 0;
    for (int i = 1; i < mCoefficient.length; ++i) {
      if (mCoefficient[i] < mCoefficient[lo]) {
        lo = i;
      }
      if (mCoefficient[i] > mCoefficient[hi]) {
        hi = i;
      }
    }
    if (lo == hi) {
      return sameCoefficient(sum, product, maxima);
    }
    mLowCoefficient = mCoefficient[lo];
    mDenominator = mCoefficient[hi] - mLowCoefficient;
    if (mCoefficient.length == 2) {
      return line(sum, product, maxima);
    }
    int freeCount = 0;
    for (int i = 0; i < mCoefficient.length; ++i) {
      if (i != lo && i != hi) {
        mFree[freeCount++] = i;
      }
    }
    mSlope = mCoefficient[mFree[0]] - mLowCoefficient;
    mGcd = Functions.GCD.l(mSlope, mDenominator);
    mModulus = mDenominator / mGcd;
    mInverse = mModulus == 1 ? 0 : Z.valueOf(mSlope / mGcd).modInverse(Z.valueOf(mModulus)).longValueExact();
    if (freeCount == 1) {
      return line(sum, product, maxima);
    }
    long total = 0;
    final long c = mCoefficient[mFree[1]];
    for (long d = -mN; d <= mN; ++d) {
      total = Math.addExact(total, line(sum - d, product - c * d, maxima + maximum(d)));
    }
    return total;
  }

  private long evenLetters(final int index, final long sum, final int maxima) {
    if (index == mEven.length) {
      for (int j = 0; j < mCoefficient.length; ++j) {
        mCoefficient[j] = mEven[j] + mEven[(j + 1) % mEven.length];
      }
      final long product = (mLength & 1) == 0 ? 0 : -mEven[0] * mEven[mEven.length - 1];
      return oddLetters(-sum, product, maxima);
    }
    long count = 0;
    for (long d = -mN; d <= mN; ++d) {
      mEven[index] = d;
      count = Math.addExact(count, evenLetters(index + 1, sum + d, maxima + maximum(d)));
    }
    return count;
  }

  @Override
  public Z next() {
    mEven[0] = ++mN;
    // Anchor a positive maximum at index zero. A word with j maximal
    // absolute letters has j anchors among the 2 * length signed rotations.
    final long weighted = evenLetters(1, mN, 1);
    mTotal = mTotal.add(Z.valueOf(weighted).multiply(2L * mLength).divide(mScale));
    return mTotal;
  }
}
