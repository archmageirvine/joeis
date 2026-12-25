package irvine.oeis.a172;

import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A172099 Irregular triangle T(n, k) = [x^k]( p(n, x) ), where p(n, x) = x^(2*n-1)*p(n-1, x) + p(n-2, x) with p(0, x) = 1 and p(1, x) = 1 + x, read by rows.
 * @author Gregory Morse
 */
public class A172099 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A172099() {
    super(0, 0, n -> shiftedRecurrence(n, 2, -1));
  }
}
