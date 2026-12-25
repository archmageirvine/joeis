package irvine.oeis.a123;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A123670 Triangle read by rows: T(n,k) is the coefficient of x^k of the polynomial n(n-x)(n-2x)(n-3x)...(n-(n-1)x) (n&gt;=1, 0&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A123670 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A123670() {
    super(1, 1, n -> product(0, n - 1, k -> Polynomial.create(n, -k)));
  }
}
