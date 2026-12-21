package irvine.oeis.a231;

import irvine.math.polynomial.Polynomial;

/**
 * A231730 Triangular array read by rows: row n shows the coefficients of the polynomial u(n) = c(0) + c(1)*x + ... + c(n)*x^(n) which is the numerator of the n-th convergent of the continued fraction [k, k, k, ... ], where k = x + 1/2.
 * @author Gregory Morse
 */
public class A231730 extends A231154 {

  /** Construct the sequence. */
  public A231730() {
    super(Polynomial.create(1, 2), Polynomial.create(2), true);
  }
}
