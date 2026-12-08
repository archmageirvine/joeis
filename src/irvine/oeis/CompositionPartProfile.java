package irvine.oeis;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts compositions by the sizes of parts occurring at least once.
 * @author Gregory Morse
 */
public final class CompositionPartProfile {

  private static final class Source {
    private final BigInteger[] mExact;
    private final BigInteger[] mDiff;

    private Source(final BigInteger[] exact) {
      mExact = exact;
      mDiff = exact.clone();
    }

    private BigInteger remove(final int length) {
      if (length >= mExact.length) {
        return BigInteger.ZERO;
      }
      final BigInteger result = mExact[length];
      mExact[length] = null;
      return result;
    }

    private BigInteger advance(final int remaining) {
      // The forward differences of sum_h binomial(l,h) f(h) at
      // l=0 are f(h). Pascal's identity advances them by additions.
      final int stop = Math.min(mDiff.length - 1, remaining + 1);
      for (int j = 0; j < stop; ++j) {
        mDiff[j] = mDiff[j].add(mDiff[j + 1]);
      }
      if (remaining + 1 < mDiff.length) {
        mDiff[remaining + 1] = null;
      }
      return mDiff[0];
    }
  }

  private final boolean mSigned;
  private final boolean mOverline;
  private BigInteger[] mTotals = {};
  private BigInteger[] mLengthTotals;
  private int mBits;
  private int mBias;
  private BigInteger mMask;

  /**
   * Choose the statistic counted by this profile.
   * @param signed true for distinct odd sizes minus distinct even sizes,
   *               false for the number of distinct sizes
   */
  public CompositionPartProfile(final boolean signed) {
    this(signed, false);
  }

  private CompositionPartProfile(final boolean signed, final boolean overline) {
    mSigned = signed;
    mOverline = overline;
  }

  private BigInteger reflect(final BigInteger profile) {
    final int stride = mBits / Byte.SIZE;
    final byte[] input = profile.toByteArray();
    final byte[] reflected = new byte[(2 * mBias + 1) * stride];
    int from = input.length;
    int to = 0;
    while (from > 0) {
      final int count = Math.min(stride, from);
      System.arraycopy(input, from - count, reflected, to + stride - count, count);
      from -= count;
      to += stride;
    }
    return new BigInteger(1, reflected);
  }

  private void ensure(final int n) {
    if (n < mTotals.length) {
      return;
    }
    int capacity = Math.max(16, mTotals.length - 1);
    while (capacity < n) {
      capacity = Math.multiplyExact(capacity, 2);
    }
    mBits = (capacity / Byte.SIZE + 1) * Byte.SIZE;
    mBias = mSigned ? Functions.SQRT.i(capacity) + 1 : 0;
    mMask = BigInteger.ONE.shiftLeft(mBits).subtract(BigInteger.ONE);
    final BigInteger empty = BigInteger.ONE.shiftLeft(mBias * mBits);
    final BigInteger[] totals = new BigInteger[capacity + 1];
    final BigInteger[] lengths = mOverline ? new BigInteger[capacity + 1] : null;
    final Source[] sources = new Source[capacity + 1];
    totals[0] = empty;
    if (mOverline) {
      lengths[0] = BigInteger.ZERO;
    }
    sources[0] = new Source(new BigInteger[] {empty});
    for (int total = 1; total <= capacity; ++total) {
      final int remaining = capacity - total;
      final BigInteger[] exact = new BigInteger[Math.min(total, remaining) + 1];
      Arrays.fill(exact, BigInteger.ZERO);
      BigInteger sum = BigInteger.ZERO;
      BigInteger lengthSum = BigInteger.ZERO;
      for (int length = 1; length <= total; ++length) {
        final Source source = sources[total - length];
        final BigInteger noOnes = source.remove(length);
        final BigInteger withOnes = source.advance(remaining).subtract(noOnes);
        // Subtracting one from each part swaps odd and even sizes.
        // Reflect after the transform, not at every addition. The
        // contribution from words with ones then shifts by one.
        final BigInteger word;
        if (mOverline) {
          // A newly present part size can be overlined or not.
          word = noOnes.add(withOnes.shiftLeft(1));
          lengthSum = lengthSum.add(word.multiply(BigInteger.valueOf(length)));
        } else {
          word = mSigned ? reflect(noOnes.add(withOnes.shiftRight(mBits))) : noOnes.add(withOnes.shiftLeft(mBits));
        }
        sum = sum.add(word);
        if (length < exact.length) {
          exact[length] = word;
        }
      }
      totals[total] = sum;
      if (mOverline) {
        lengths[total] = lengthSum;
      }
      sources[total] = new Source(exact);
    }
    // At total <= capacity each lane counts at most 2^capacity
    // compositions, even in a forward difference. No carry can
    // enter an adjacent lane.
    mTotals = totals;
    mLengthTotals = lengths;
  }

  /**
   * Get a profile coefficient.
   * @param n total of the composition
   * @param index distinct sizes, or the signed difference
   * @return the number of compositions
   */
  public Z count(final int n, final int index) {
    ensure(n);
    final int lane = index + mBias;
    if (lane < 0 || (mSigned && lane > 2 * mBias)) {
      return Z.ZERO;
    }
    return Z.valueOf(mTotals[n].shiftRight(Math.multiplyExact(lane, mBits)).and(mMask));
  }

  /**
   * Get one fixed profile column.
   * @param index distinct sizes, or the signed difference
   * @return function of the total
   */
  public Function<Long, Z> column(final int index) {
    return n -> count(Math.toIntExact(n), index);
  }

  /**
   * Count overcompositions, optionally weighting each by its length.
   * @param byLength true to sum lengths, false to count
   * @return function of the total
   */
  public static Function<Long, Z> overcompositions(final boolean byLength) {
    final CompositionPartProfile profile = new CompositionPartProfile(false, true);
    return n -> {
      final int k = Math.toIntExact(n);
      profile.ensure(k);
      return Z.valueOf((byLength ? profile.mLengthTotals : profile.mTotals)[k]);
    };
  }
}
