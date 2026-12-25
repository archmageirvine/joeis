package irvine.oeis.a133;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A133332 Triangle read by rows giving coefficients in expansion of (1+x+x^2+...+x^(n-2))^n in powers of x.
 * @author Gregory Morse
 */
public class A133332 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A133332() {
    super(2, 2, n -> power(geometric(n - 1), n));
  }
}
