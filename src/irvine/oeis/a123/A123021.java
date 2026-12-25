package irvine.oeis.a123;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A123021 Triangle of coefficients of (1 - x)^n*B(x/(1 - x),n), where B(x,n) is the Morgan-Voyce polynomial related to A078812.
 * @author Gregory Morse
 */
public class A123021 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A123021() {
    super(0, 0, n -> sum(0, n, k -> RING.multiply(power(Polynomial.create(1, -1), n - k), Binomial.binomial(1L + n + k, n - k)).shift(k)));
  }
}
