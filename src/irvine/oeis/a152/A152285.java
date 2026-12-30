package irvine.oeis.a152;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A152285 Triangle T, read by rows, where g.f. of row n of matrix power T^n = (n^3 + y)*y^(n-1) for n&gt;=0.
 * @author Gregory Morse
 */
public class A152285 extends CompletedRowTriangle {

  protected Z exponent(final int n) {
    return Z.valueOf(n);
  }

  protected Z subdiagonal(final int n) {
    return Z.valueOf(n).pow(3);
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    row[n] = Z.ONE;
    if (n > 0) {
      row[n - 1] = subdiagonal(n);
    }
    return UnitTriangularMatrix.solvePowerRow(this::get, row, exponent(n));
  }
}
