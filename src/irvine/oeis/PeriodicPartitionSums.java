package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Partition sums with signs repeating in pairs, read in either direction.
 * Column k of row n records signed sum 2k-n, so k counts positive cells.
 * @author Gregory Morse
 */
public class PeriodicPartitionSums extends Sequence0 {

  private final int mShift;
  private final boolean mReverse;
  private Z[][] mRows = new Z[0][];
  private int mN = 0;
  private int mK = 0;

  /**
   * Construct the sequence.
   * @param skew use +--+ instead of ++--
   * @param reverse read the parts from smallest to largest
   */
  protected PeriodicPartitionSums(final boolean skew, final boolean reverse) {
    mShift = skew ? 1 : 0;
    mReverse = reverse;
  }

  private static Z[][] triangle(final int size) {
    final Z[][] t = new Z[size][];
    for (int n = 0; n < size; ++n) {
      t[n] = new Z[n + 1];
      Arrays.fill(t[n], Z.ZERO);
    }
    t[0][0] = Z.ONE;
    return t;
  }

  private void expand(final int size) {
    mRows = triangle(size);
    // In reverse order the sign of a cell depends on the total number
    // of rows of the Ferrers diagram modulo four. Its tallest column
    // determines this residue, so count at the last column insertion.
    for (int residue = 0; residue < (mReverse ? 4 : 1); ++residue) {
      final Z[][] counts = mReverse ? triangle(size) : mRows;
      int positive = 0;
      for (int h = 1; h < size; ++h) {
        final int index = mReverse ? residue - h : h - 1;
        if (((index + mShift) & 2) == 0) {
          ++positive;
        }
        final boolean collect = mReverse && (h & 3) == residue;
        for (int n = h; n < size; ++n) {
          for (int k = 0; k <= n - h; ++k) {
            final Z ways = counts[n - h][k];
            if (!ways.isZero()) {
              counts[n][k + positive] = counts[n][k + positive].add(ways);
              if (collect) {
                mRows[n][k + positive] = mRows[n][k + positive].add(ways);
              }
            }
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (mK > mN) {
      ++mN;
      mK = 0;
    }
    if (mN == mRows.length) {
      expand(Math.max(1, 2 * mN));
    }
    return mRows[mN][mK++];
  }
}
