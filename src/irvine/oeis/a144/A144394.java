package irvine.oeis.a144;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A144394 Triangle read by rows (n &gt;= 4, 0 &lt;= k &lt;= n - 4): row n gives the coefficients in the expansion of ((x + 1)^n - (x^n + n*x^(n - 1) + n*x + 1))/x^2.
 * @author Gregory Morse
 */
public class A144394 extends PolynomialNumeratorRows {

  private static Z[] polynomial(final int n) {
    final Z[] row = new Z[n - 3];
    for (int k = 0; k < row.length; ++k) {
      row[k] = Binomial.binomial(n, k + 2);
    }
    return row;
  }

  /** Construct the sequence. */
  public A144394() {
    super(4, 4, A144394::polynomial);
  }
}
