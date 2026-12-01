package irvine.oeis.triangle;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;

/**
 * Triangles whose shifted columns are columns of powers of a common lower triangular matrix.
 * The base matrix P has P(n, 0) = 1 and P(n, k) = (P^(d*k+1))(n-k, 0) for k &gt; 0.
 * The triangle with residue r uses (P^(d*k+r))(n-k, 0) instead.
 * @author Gregory Morse
 */
public class ShiftedMatrixPowerTriangle extends Triangle {

  private final int mStep;
  private final int mResidue;
  private final MemoryFunction2<Integer, Z> mPowerColumn = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer power) {
      if (n == 0) {
        return Z.ONE;
      }
      if (power == 0) {
        return Z.ZERO;
      }
      Z sum = Z.ONE; // P(n, 0) times (P^(power-1))(0, 0)
      for (int k = 1; k <= n; ++k) {
        sum = sum.add(get(n - k, mStep * k + 1).multiply(get(k, power - 1)));
      }
      return sum;
    }
  };

  /**
   * Construct the triangle.
   * @param step coefficient of the column index in the power
   * @param residue constant term in the power
   */
  public ShiftedMatrixPowerTriangle(final int step, final int residue) {
    mStep = step;
    mResidue = residue;
    hasRAM(true);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mPowerColumn.get(n - k, mStep * k + mResidue);
  }
}
