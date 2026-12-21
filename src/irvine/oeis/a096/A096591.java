package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A096591 Triangle T, read by rows, such that the matrix square shifts T one place diagonally left and upward, with T(n,0)=T(n,n)=1 for n&gt;=0.
 * @author Gregory Morse
 */
public class A096591 extends CompletedRowTriangle {

  private final int mPower;

  /**
   * Construct the triangle.
   * @param power matrix exponent
   */
  protected A096591(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A096591() {
    this(2);
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[0] = Z.ONE;
    row[n] = Z.ONE;
    if (n > 1) {
      System.arraycopy(UnitTriangularMatrix.powerRow(this::get, n - 2, mPower), 0, row, 1, n - 1);
    }
    return row;
  }
}
