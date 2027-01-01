package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A102583 Triangular matrix, read by rows, where row n is formed from the first differences of row (n-1) of its inverse matrix square, with an appended '1' for the main diagonal.
 * @author Gregory Morse
 */
public class A102583 extends Triangle {

  private Z[] mSquare;

  /** Construct the sequence. */
  public A102583() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return Z.ONE;
    }
    if (k == 0) {
      mSquare = UnitTriangularMatrix.powerRow(this::get, n - 1, -2);
      return mSquare[0];
    }
    return mSquare[k].subtract(mSquare[k - 1]);
  }
}
