package irvine.oeis.a231;

import irvine.math.polynomial.Polynomial;

/**
 * A231727 Triangular array read by rows: row n shows the coefficients of the polynomial u(n) = c(0) + c(1)*x + ... + c(n)*x^n which is the denominator of the n-th convergent of the continued fraction [k, k, k, ... ], where k = (x + 1)/(x - 1).
 * @author Gregory Morse
 */
public class A231727 extends A231154 {

  /** Construct the sequence. */
  public A231727() {
    super(Polynomial.create(1, 1), Polynomial.create(-1, 1), false);
  }
}
