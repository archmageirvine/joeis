package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A132845 Row n is row n of the nth power of the row-compressed triangle A132844.
 * @author Gregory Morse
 */
public class A132845 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.powerRow((r, k) -> get(k + (r - k) / 2, k), n, n);
  }
}
