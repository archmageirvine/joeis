package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A132845 Triangle, read by rows, where row n equals row n of matrix power A132844^n for n&gt;=0, where triangle A132844 is defined by: A132844(n,k) = T( [(n+k)/2], k) for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A132845 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    return UnitTriangularMatrix.powerRow((r, k) -> get(k + (r - k) / 2, k), n, n);
  }
}
