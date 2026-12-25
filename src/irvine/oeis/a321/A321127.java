package irvine.oeis.a321;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A321127 Irregular triangle read by rows: row n gives the coefficients in the expansion of ((x + 1)^(2*n) + (x^2 - 1)*(2*(x + 1)^n - 1))/x.
 * @author Gregory Morse
 */
public class A321127 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A321127() {
    super(0, 0, n -> RING.add(power(Polynomial.create(1, 1), 2 * n),
      RING.multiply(Polynomial.create(-1, 0, 1), RING.subtract(RING.multiply(power(Polynomial.create(1, 1), n), Z.TWO), RING.one()))).shift(-1));
  }
}
