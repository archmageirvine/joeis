package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A125653 Triangle T, read by rows, where column k equals the eigensequence of matrix power T^k.
 * @author Gregory Morse
 */
public class A125653 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.ONE;
    for (int k = 0; k < n; ++k) {
      final Z[] power = UnitTriangularMatrix.powerRow(this::get, n - k - 1, k);
      Z sum = Z.ZERO;
      for (int j = 0; j < power.length; ++j) {
        sum = sum.add(power[j].multiply(get(j + k, k)));
      }
      row[k] = sum;
    }
    return row;
  }
}
