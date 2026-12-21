package irvine.oeis.base;

import java.util.Arrays;
import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Flatten rows obtained from the one-based positions of set bits, low bit first.
 * @author Gregory Morse
 */
public class BinaryIndexRows extends AbstractSequence {

  private final Sequence mSource;
  private final Function<int[], int[]> mRow;
  private int[] mValues = new int[0];
  private int mPos;

  /**
   * Construct the triangle.
   * @param offset first index
   * @param source row arguments
   * @param row map binary indices to a row
   */
  protected BinaryIndexRows(final int offset, final Sequence source, final Function<int[], int[]> row) {
    super(offset);
    mSource = source;
    mRow = row;
  }

  /** Positions of ones, starting at 1. */
  public static int[] indices(final Z n) {
    final int[] p = new int[n.bitCount()];
    int k = 0;
    for (int j = 0; j < n.bitLength(); ++j) {
      if (n.testBit(j)) {
        p[k++] = j + 1;
      }
    }
    return p;
  }

  /** Lengths of maximal runs of consecutive or nonconsecutive indices. */
  public static int[] lengths(final int[] p, final boolean consecutive) {
    final int[] lengths = new int[p.length];
    int k = 0;
    for (int j = 0; j < p.length; ++j) {
      if (j == 0 || (p[j] == p[j - 1] + 1) != consecutive) {
        ++k;
      }
      ++lengths[k - 1];
    }
    return Arrays.copyOf(lengths, k);
  }

  @Override
  public Z next() {
    while (mPos == mValues.length) {
      final Z n = mSource.next();
      if (n == null) {
        return null;
      }
      mValues = mRow.apply(indices(n));
      mPos = 0;
    }
    return Z.valueOf(mValues[mPos++]);
  }
}
