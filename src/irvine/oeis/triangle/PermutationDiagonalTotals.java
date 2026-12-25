package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Totals over diagonals of all permutation matrices of a given order.
 * @author Gregory Morse
 */
public class PermutationDiagonalTotals extends Sequence1 {

  private final boolean mNormalize;
  private int mN = 0;
  private int mK = 0;
  private Z mFactorial;

  /**
   * Choose whether to divide the entries by the factorial of the diagonal's distance.
   * @param normalize divide by the factorial of the absolute diagonal index
   */
  protected PermutationDiagonalTotals(final boolean normalize) {
    mNormalize = normalize;
  }

  @Override
  public Z next() {
    if (mK >= mN) {
      mFactorial = Functions.FACTORIAL.z(mN++);
      mK = 1 - mN;
    }
    final int t = Math.abs(mK++);
    final Z total = mFactorial.multiply(mN - t);
    return mNormalize ? total.divide(Functions.FACTORIAL.z(t)) : total;
  }
}
