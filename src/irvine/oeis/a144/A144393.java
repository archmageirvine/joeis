package irvine.oeis.a144;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A144393 Triangle read by rows (n &gt;= 0, 0 &lt;= k &lt;= n): row n gives the coefficients in the expansion of x^n + n*x^(n - 1) + n*x + 1.
 * @author Gregory Morse
 */
public class A144393 extends PolynomialNumeratorRows {

  private static Z[] polynomial(final int n) {
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    row[0] = Z.ONE;
    row[n] = row[n].add(1);
    if (n > 0) {
      row[1] = row[1].add(n);
      row[n - 1] = row[n - 1].add(n);
    }
    return row;
  }

  /** Construct the sequence. */
  public A144393() {
    super(0, 0, A144393::polynomial);
  }
}
