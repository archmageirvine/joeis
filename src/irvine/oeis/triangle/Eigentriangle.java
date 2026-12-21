package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * Toeplitz triangle with each column scaled by the preceding row sum.
 * Either the first column or the row sums determine the whole triangle.
 * @author Gregory Morse
 */
public class Eigentriangle extends BaseTriangle {

  /** The input sequence. */
  protected enum Input {
    /** First column. */
    COLUMN,
    /** Row sums. */
    SUMS
  }

  private final Sequence mSource;
  private final Input mInput;
  private final List<Z> mColumn = new ArrayList<>();
  private final List<Z> mDiagonal = new ArrayList<>();

  /**
   * Construct the triangle.
   * @param offset sequence offset
   * @param source input terms
   * @param input which edge is given
   */
  protected Eigentriangle(final int offset, final Sequence source, final Input input) {
    super(offset, 0, 0);
    hasRAM(true);
    mSource = source;
    mInput = input;
    mDiagonal.add(Z.ONE);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    while (mColumn.size() <= n) {
      final int row = mColumn.size();
      Z sum = Z.ZERO;
      for (int j = 1; j <= row; ++j) {
        sum = sum.add(mColumn.get(row - j).multiply(mDiagonal.get(j)));
      }
      final Z t = mSource.next();
      mColumn.add(mInput == Input.COLUMN ? t : t.subtract(sum));
      mDiagonal.add(mInput == Input.COLUMN ? t.add(sum) : t);
    }
    return mColumn.get(n - k).multiply(mDiagonal.get(k));
  }
}
