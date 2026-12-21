package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A098539 Lower triangular matrix T, read by rows, that shifts left one column under the matrix square of T, with T(n,0)=T(n,1) for n&gt;0 and T(n,n)=1 for n&gt;=0.
 * @author Gregory Morse
 */
public class A098539 extends CompletedRowTriangle {

  protected Z first(final int n, final Z second) {
    return second;
  }

  @Override
  protected Z[] computeRow(final int n) {
    if (n == 0) {
      return new Z[] {Z.ONE};
    }
    final Z[] row = new Z[n + 1];
    System.arraycopy(UnitTriangularMatrix.powerRow(this::get, n - 1, 2), 0, row, 1, n);
    row[0] = first(n, row[1]);
    return row;
  }
}
