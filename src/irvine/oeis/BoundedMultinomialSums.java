package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Sums of multinomial coefficients over bounded block sizes.
 * @author Gregory Morse
 */
public final class BoundedMultinomialSums {

  private final int mMinimum;
  private final boolean mSigned;
  private final boolean mUnordered;
  private final Map<Integer, State> mColumns = new HashMap<>();

  /**
   * Choose the kind of block count to compute.
   * @param minimum smallest block size, zero or one
   * @param signed weight each term by minus one to its total size
   * @param unordered count unordered nonempty blocks
   */
  public BoundedMultinomialSums(final int minimum, final boolean signed, final boolean unordered) {
    if (minimum < 0 || minimum > 1 || unordered && minimum == 0) {
      throw new IllegalArgumentException("Invalid block size");
    }
    mMinimum = minimum;
    mSigned = signed;
    mUnordered = unordered;
  }

  private final class State {
    private final int mMaximum;
    private int mBlocks;
    private Z[] mRow = {Z.ONE};
    private Z mSum = Z.ONE;

    State(final int maximum) {
      mMaximum = maximum;
    }

    private void advance() {
      final Z[] next = new Z[Math.addExact(mRow.length, mMaximum - mMinimum)];
      Arrays.fill(next, Z.ZERO);
      final int offset = mBlocks * mMinimum;
      for (int j = 0; j < mRow.length; ++j) {
        final Z value = mRow[j];
        final long size = offset + (long) j;
        Z binomial = mMinimum == 0 ? Z.ONE : Z.valueOf(size + 1);
        for (int k = mMinimum; k <= mMaximum; ++k) {
          final int target = j + k - mMinimum;
          next[target] = next[target].add(value.multiply(binomial));
          if (k < mMaximum) {
            binomial = binomial.multiply(size + k + 1).divide(k + 1);
          }
        }
      }
      ++mBlocks;
      mSum = Z.ZERO;
      for (int j = 0; j < next.length; ++j) {
        if (mUnordered) {
          // All blocks are nonempty, so every partition has exactly mBlocks
          // choices for the last block in this recurrence.
          next[j] = next[j].divide(mBlocks);
        }
        mSum = mSum.signedAdd(!mSigned || ((j + mBlocks * mMinimum) & 1) == 0, next[j]);
      }
      mRow = next;
    }

    Z at(final int blocks) {
      if (blocks < mBlocks) {
        mBlocks = 0;
        mRow = new Z[] {Z.ONE};
        mSum = Z.ONE;
      }
      while (mBlocks < blocks) {
        advance();
      }
      return mSum;
    }
  }

  /**
   * Sum over all allowed sizes, retaining the latest row at each bound.
   * @param maximum largest block size
   * @param blocks number of blocks
   * @return the sum
   */
  public Z sum(final int maximum, final int blocks) {
    if (blocks == 0) {
      return Z.ONE;
    }
    return maximum < mMinimum ? Z.ZERO : mColumns.computeIfAbsent(maximum, State::new).at(blocks);
  }

  /**
   * Sum over all allowed sizes with no retained column cache.
   * @param maximum largest block size
   * @param blocks number of blocks
   * @return the sum
   */
  public Z single(final int maximum, final int blocks) {
    if (blocks == 0) {
      return Z.ONE;
    }
    return maximum < mMinimum ? Z.ZERO : new State(maximum).at(blocks);
  }
}
