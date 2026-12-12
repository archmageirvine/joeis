package irvine.math.z;

import java.util.TreeMap;

import irvine.math.function.Functions;

/**
 * Operations on the multiset of lengths of zero or one runs in a binary word.
 * @author Gregory Morse
 */
public final class BinaryRunType {

  private BinaryRunType() { }

  private static final class Runs {
    private final boolean mDigit;
    private final TreeMap<Integer, Integer> mCounts = new TreeMap<>();
    private int mOpen = 0;
    private int mTotal = 0;
    private int mRuns = 0;

    private Runs(final Z n, final boolean digit) {
      mDigit = digit;
      int length = 0;
      for (int k = n.bitLength() - 1; k >= 0; --k) {
        if (n.testBit(k) == digit) {
          ++length;
        } else if (length > 0) {
          record(length);
          length = 0;
        }
      }
      if (length > 0) {
        record(length);
      }
    }

    private void record(final int length) {
      mCounts.merge(length, 1, Integer::sum);
      mTotal += length;
      ++mRuns;
    }

    private boolean canAppend(final boolean bit, final int suffix) {
      // The remaining runs use their remaining tracked bits and one
      // separating bit per gap. Extra opposite bits can be put at the end.
      if (bit == mDigit) {
        return !mCounts.isEmpty() && mCounts.lastKey() > mOpen
          && suffix >= mTotal - mOpen - 1 + mRuns - 1;
      }
      if (mOpen > 0) {
        return mCounts.containsKey(mOpen) && suffix >= mTotal - mOpen + Math.max(0, mRuns - 2);
      }
      return suffix >= mTotal + Math.max(0, mRuns - 1);
    }

    private void append(final boolean bit) {
      if (bit == mDigit) {
        ++mOpen;
      } else if (mOpen > 0) {
        mCounts.compute(mOpen, (k, v) -> v == 1 ? null : v - 1);
        mTotal -= mOpen;
        --mRuns;
        mOpen = 0;
      }
    }

    private Z complete(final Z prefix, final int length) {
      Z word = prefix;
      for (int k = length - 1; k >= 0; --k) {
        final boolean bit = !canAppend(false, k);
        word = word.shiftLeft(1);
        if (bit) {
          word = word.setBit(0);
        }
        append(bit);
      }
      return word;
    }

    private Z arrangements() {
      Z count = Functions.FACTORIAL.z(mRuns);
      for (final int multiplicity : mCounts.values()) {
        count = count.divide(Functions.FACTORIAL.z(multiplicity));
      }
      return count;
    }
  }

  /**
   * Find the least positive word having the same multiset of the specified runs.
   * @param n positive input word
   * @param digit true for one runs, false for zero runs
   * @return the least matching word
   */
  public static Z least(final Z n, final boolean digit) {
    final Runs runs = new Runs(n, digit);
    final int length = Math.max(1, runs.mTotal + runs.mRuns - (digit ? 1 : 0));
    runs.append(true);
    return runs.complete(Z.ONE, length - 1);
  }

  /**
   * Find the next larger word having the same multiset of the specified runs.
   * @param n positive input word
   * @param digit true for one runs, false for zero runs
   * @return the least matching word greater than n
   */
  public static Z successor(final Z n, final boolean digit) {
    final Runs path = new Runs(n, digit);
    int pivot = -1;
    for (int k = n.bitLength() - 1; k >= 0; --k) {
      final boolean bit = n.testBit(k);
      if (!bit && path.canAppend(true, k)) {
        pivot = k;
      }
      path.append(bit);
    }
    final Runs remaining = new Runs(n, digit);
    if (pivot < 0) {
      // Appending 0 preserves one runs; prepending 1 preserves zero runs.
      remaining.append(true);
      return remaining.complete(Z.ONE, n.bitLength());
    }
    final Z prefix = n.shiftRight(pivot).add(1);
    for (int k = prefix.bitLength() - 1; k >= 0; --k) {
      remaining.append(prefix.testBit(k));
    }
    return remaining.complete(prefix, pivot);
  }

  /**
   * Count words with both the same multiset of zero runs and of one runs.
   * @param n positive input word
   * @return the number of matching words
   */
  public static Z count(final Z n) {
    return new Runs(n, true).arrangements().multiply(new Runs(n, false).arrangements());
  }
}
