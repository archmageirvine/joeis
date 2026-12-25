package irvine.oeis.a156;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A156578 Triangle of coefficients of 1 - (n+1)*x^n + n*x^(n+1), read by rows.
 * @author Gregory Morse
 */
public class A156578 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A156578() {
    super(0, 0, n -> RING.add(RING.one(), Polynomial.create(-n - 1L, n).shift(n)));
  }
}
