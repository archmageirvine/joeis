package irvine.oeis.a098;

import irvine.math.polynomial.EulerPolynomials;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A098434 Triangle read by rows: coefficients of Genocchi polynomials G(n,x); n times the Euler polynomials.
 * @author Gregory Morse
 */
public class A098434 extends BaseTriangle {
  /** Construct the sequence. */
  public A098434() {
    super(1, 1, 0, n -> n + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return EulerPolynomials.eulerPolynomial(n - 1).coeff(n - 1 - k).multiply(n).toZ();
  }
}
