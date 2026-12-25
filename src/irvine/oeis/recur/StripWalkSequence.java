package irvine.oeis.recur;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts walks with unit horizontal steps confined to a finite strip.
 * @author Gregory Morse
 */
public class StripWalkSequence extends Sequence0 {

  /** Emit all endpoint counts at each length. */
  protected static final int ALL_ENDPOINTS = -1;
  /** Emit the sum over all endpoints at each length. */
  protected static final int TOTAL = -2;

  private final int[][] mSteps;
  private final int mEnd;
  private Z[] mCounts;
  private int mPosition;
  private int mLength;

  /**
   * Construct the sequence.
   * @param height maximum height
   * @param start starting height
   * @param end fixed endpoint, or a marker to emit all endpoints or their sum
   * @param steps vertical steps in the order of the repeating step sets
   */
  protected StripWalkSequence(final int height, final int start, final int end, final int[]... steps) {
    mSteps = steps;
    mEnd = end;
    mCounts = new Z[height + 1];
    Arrays.fill(mCounts, Z.ZERO);
    mCounts[start] = Z.ONE;
    mPosition = end < 0 ? 0 : end;
  }

  private void advance() {
    final Z[] counts = new Z[mCounts.length];
    Arrays.fill(counts, Z.ZERO);
    for (final int step : mSteps[mLength++ % mSteps.length]) {
      for (int h = Math.max(0, -step); h < Math.min(mCounts.length, mCounts.length - step); ++h) {
        counts[h + step] = counts[h + step].add(mCounts[h]);
      }
    }
    mCounts = counts;
  }

  @Override
  public Z next() {
    final Z result;
    if (mEnd == TOTAL) {
      Z sum = Z.ZERO;
      for (final Z count : mCounts) {
        sum = sum.add(count);
      }
      result = sum;
    } else {
      result = mCounts[mPosition];
    }
    if (mEnd != ALL_ENDPOINTS || ++mPosition == mCounts.length) {
      advance();
      mPosition = mEnd < 0 ? 0 : mEnd;
    }
    return result;
  }
}
