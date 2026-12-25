package irvine.oeis.a123;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A123226 Irregular triangle formed by coefficients of the polynomials p(k,x) = (x^k - Sum_{j=0..k-1} x^j )*p(k - 1, x), with p(0,x)=1, p(1,x)=x+1, read by rows.
 * @author Gregory Morse
 */
public class A123226 extends PolynomialNumeratorRows {

  private static Z[] recurrence(final int n) {
    if (n == 0) {
      return new Z[] {Z.ONE};
    }
    Z[] row = {Z.ONE, Z.ONE};
    for (int k = 2; k <= n; ++k) {
      final Z[] factor = new Z[k + 1];
      Arrays.fill(factor, Z.NEG_ONE);
      factor[k] = Z.ONE;
      row = product(row, factor);
    }
    return row;
  }

  /** Construct the sequence. */
  public A123226() {
    super(1, 0, A123226::recurrence);
  }
}
