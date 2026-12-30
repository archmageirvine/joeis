package irvine.oeis.a260;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A260687 Triangular array with n-th row giving coefficients of polynomial Product_{k = 2..n} (k + n*t) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A260687 extends CompletedRowTriangle {

  /** Construct the sequence. */
  public A260687() {
    setOffset(1);
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    row[0] = Z.ONE;
    for (int j = 2; j <= n + 1; ++j) {
      for (int i = j - 1; i > 0; --i) {
        row[i] = row[i].multiply(j).add(row[i - 1].multiply(n + 1));
      }
      row[0] = row[0].multiply(j);
    }
    return row;
  }
}
