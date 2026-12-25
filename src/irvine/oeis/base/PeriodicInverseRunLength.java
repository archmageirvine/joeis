package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Inverse run-length rows with periodic initial symbols, or their phase limits.
 * @author Gregory Morse
 */
public class PeriodicInverseRunLength extends Sequence1 {

  /** The part of the array to emit. */
  protected enum Output {
    /** Rows concatenated. */
    ROWS,
    /** Row lengths. */
    LENGTHS,
    /** Limit of the subsequence of rows with a given phase. */
    LIMIT
  }

  private final Output mOutput;
  private final int[] mPeriod;
  private byte[] mRow;
  private int mPhase;
  private int mPosition = 0;
  private boolean mFirst = true;

  /**
   * Construct the sequence.
   * @param output part of the array to emit
   * @param phase initial phase of the period
   * @param period cyclic word of first symbols
   */
  protected PeriodicInverseRunLength(final Output output, final int phase, final int... period) {
    mOutput = output;
    mPeriod = period.clone();
    mPhase = phase;
    mRow = new byte[] {(byte) period[phase]};
  }

  static byte[] expand(final byte[] lengths, final int first, final int limit) {
    long size = 0;
    for (final byte length : lengths) {
      size += length;
    }
    final byte[] result = new byte[Math.toIntExact(Math.min(size, limit))];
    int start = 0;
    int symbol = first;
    for (int k = 0; start < result.length; ++k) {
      final int end = start + Math.min(result.length - start, lengths[k]);
      Arrays.fill(result, start, end, (byte) symbol);
      start = end;
      symbol = 3 - symbol;
    }
    return result;
  }

  private void advance() {
    mPhase = (mPhase + 1) % mPeriod.length;
    mRow = expand(mRow, mPeriod[mPhase], Integer.MAX_VALUE);
  }

  @Override
  public Z next() {
    if (mOutput == Output.LENGTHS) {
      if (!mFirst) {
        advance();
      }
      mFirst = false;
      return Z.valueOf(mRow.length);
    }
    while (mPosition == mRow.length) {
      if (mOutput == Output.ROWS) {
        advance();
        mPosition = 0;
      } else {
        // Full cycles preserve the generated prefix for the chosen phase.
        for (int k = 0; k < mPeriod.length; ++k) {
          advance();
        }
      }
    }
    return Z.valueOf(mRow[mPosition++]);
  }
}
