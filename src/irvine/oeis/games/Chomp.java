package irvine.oeis.games;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Statistics of Chomp positions represented by partitions.
 * @author Gregory Morse
 */
public class Chomp extends AbstractSequence {

  /** Statistics of the legal moves or the Grundy value of a position. */
  public enum Statistic {
    /** Positions with a given Grundy value. */
    GRUNDY,
    /** Self-conjugate positions with a given Grundy value. */
    SELF,
    /** Winning positions. */
    WINNING,
    /** Positions with exactly one winning move. */
    UNIQUE,
    /** Positions with more than one winning move. */
    MULTIPLE,
    /** All winning moves. */
    MOVES,
    /** Distribution by Grundy value, read by rows. */
    TRIANGLE
  }

  private final Statistic mStatistic;
  private final int mValue;
  private final List<int[]> mPartitions = new ArrayList<>();
  private final List<byte[]> mGrundy = new ArrayList<>();
  private int[] mParts;
  private int[][] mSize;
  private int[][] mRank;
  private boolean[] mSeen;
  private long[] mCounts;
  private int mN = 0;
  private int mK = 0;
  private long mTotal = 0;

  /**
   * Construct the sequence.
   * @param statistic quantity to count
   * @param value Grundy value for a single column
   */
  public Chomp(final Statistic statistic, final int value) {
    super(statistic == Statistic.WINNING ? 0 : 1);
    mStatistic = statistic;
    mValue = value;
    mN = getOffset() - 1;
    mK = mN;
    mPartitions.add(new int[] {1});
    mGrundy.add(new byte[0]);
  }

  private boolean selfConjugate(final int height) {
    if (mParts[height] != height) {
      return false;
    }
    int width = height;
    for (int k = 1; k <= height; ++k) {
      while (mParts[height - width + 1] < k) {
        --width;
      }
      if (mParts[height - k + 1] != width) {
        return false;
      }
    }
    return true;
  }

  private void record(final int height, final int rank) {
    Arrays.fill(mSeen, false);
    int wins = 0;
    // The first move eats the poisoned square and is not a legal option.
    for (int j = 1; j < mN; ++j) {
      final int g = mGrundy.get(mSize[height][j])[mRank[height][j]] & 0xFF;
      mSeen[g] = true;
      if (g == 0) {
        ++wins;
      }
    }
    int mex = 0;
    while (mSeen[mex]) {
      ++mex;
    }
    mGrundy.get(mN)[rank] = (byte) mex;
    if (mStatistic != Statistic.SELF || selfConjugate(height)) {
      ++mCounts[mex];
    }
    if (mStatistic == Statistic.MOVES) {
      mTotal += wins;
    } else if ((mStatistic == Statistic.UNIQUE && wins == 1)
      || (mStatistic == Statistic.MULTIPLE && wins > 1)
      || (mStatistic == Statistic.WINNING && wins > 0)) {
      ++mTotal;
    }
  }

  // Prepend a row. The rank within a size is lexicographic: all partitions
  // with largest part less than r precede those beginning with r.
  private void extend(final int height, final int size, final int rank) {
    final int left = mN - size;
    final int previous = mParts[height];
    final int h = height + 1;
    final int[] sizes = mSize[h];
    final int[] ranks = mRank[h];
    final int[] oldSizes = mSize[height];
    final int[] oldRanks = mRank[height];
    for (int r = Math.max(1, previous); r <= left; ++r) {
      if (r > left / 2 && r != left) {
        r = left;
      }
      mParts[h] = r;
      // A cut in the new row to width c also caps every old row at c.
      for (int c = 1; c < r; ++c) {
        sizes[c] = c + (c < previous ? oldSizes[c] : size);
        ranks[c] = mPartitions.get(sizes[c])[c - 1] + (c < previous ? oldRanks[c] : rank);
      }
      // A cut in an old row leaves the new row intact.
      for (int j = 0; j < size; ++j) {
        sizes[r + j] = r + oldSizes[j];
        ranks[r + j] = mPartitions.get(sizes[r + j])[r - 1] + oldRanks[j];
      }
      final int newRank = mPartitions.get(size + r)[r - 1] + rank;
      if (r == left) {
        record(h, newRank);
      } else {
        extend(h, size + r, newRank);
      }
    }
  }

  private void advance() {
    final int[] p = new int[mN + 1];
    for (int r = 1; r <= mN; ++r) {
      p[r] = Math.addExact(p[r - 1], mPartitions.get(mN - r)[Math.min(r, mN - r)]);
    }
    mPartitions.add(p);
    mGrundy.add(new byte[p[mN]]);
    mParts = new int[mN + 1];
    mSize = new int[mN + 1][mN];
    mRank = new int[mN + 1][mN];
    mSeen = new boolean[mN];
    mCounts = new long[mN];
    mTotal = 0;
    extend(0, 0, 0);
  }

  @Override
  public Z next() {
    if (mK == mN) {
      if (++mN == 0) {
        mK = 0;
        return Z.ONE;
      }
      advance();
      mK = 0;
    }
    if (mStatistic == Statistic.TRIANGLE) {
      return Z.valueOf(mCounts[mK++]);
    }
    mK = mN;
    if (mStatistic == Statistic.GRUNDY || mStatistic == Statistic.SELF) {
      return mValue < mN ? Z.valueOf(mCounts[mValue]) : Z.ZERO;
    }
    return Z.valueOf(mTotal);
  }
}
