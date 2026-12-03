package irvine.oeis.triangle;

import java.util.Arrays;
import java.util.function.IntToLongFunction;

import irvine.math.z.Z;

/**
 * A unit triangle built from powers of its preceding rows.
 * @author Gregory Morse
 */
public class PreviousRowPowerTriangle extends CompletedRowTriangle {

  private final IntToLongFunction mPower;
  private final boolean mSubdiagonal;
  private final boolean mScale;

  /**
   * Construct a triangle with row n below its diagonal obtained from row n-1 of T^p.
   * @param power the exponent as a function of n
   * @param subdiagonal whether to set T(n,n-1)=n separately
   * @param scale whether to multiply column k by k+1 below the diagonal
   */
  protected PreviousRowPowerTriangle(final IntToLongFunction power, final boolean subdiagonal, final boolean scale) {
    mPower = power;
    mSubdiagonal = subdiagonal;
    mScale = scale;
  }

  @Override
  protected Z[] computeRow(final int n) {
    if (n == 0) {
      return new Z[] {Z.ONE};
    }
    final Z[] row = Arrays.copyOf(UnitTriangularMatrix.powerRow(this::get, n - 1, mPower.applyAsLong(n)), n + 1);
    if (mScale) {
      for (int k = 0; k < n; ++k) {
        row[k] = row[k].multiply(k + 1);
      }
    }
    if (mSubdiagonal) {
      row[n - 1] = Z.valueOf(n);
    }
    row[n] = Z.ONE;
    return row;
  }
}
