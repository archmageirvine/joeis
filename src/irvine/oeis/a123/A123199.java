package irvine.oeis.a123;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A123199 Irregular triangle read by rows: row n is the expansion of (1 + 2*x - x^2)^n.
 * @author Gregory Morse
 */
public class A123199 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A123199() {
    super(0, 0, n -> power(Polynomial.create(1, 2, -1), n));
  }
}
