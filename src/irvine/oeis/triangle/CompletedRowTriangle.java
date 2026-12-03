package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * A triangle whose rows must be constructed as units before streaming their entries.
 * @author Gregory Morse
 */
public abstract class CompletedRowTriangle extends Triangle {

  private Z[] mCompleteRow;
  private int mCompleteIndex = -1;

  /**
   * Construct row n using only already completed rows.
   * @param n row index
   * @return the complete row
   */
  protected abstract Z[] computeRow(final int n);

  @Override
  protected final Z compute(final int n, final int k) {
    if (mCompleteIndex != n) {
      mCompleteRow = computeRow(n);
      mCompleteIndex = n;
    }
    return mCompleteRow[k];
  }
}
