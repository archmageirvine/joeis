package irvine.oeis.a143;

import irvine.math.polynomial.HermitePolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A143507 Triangle of coefficients of x^n*H_n(x + 1/x), where H_n(x) is the Hermite polynomial of order n.
 * @author Gregory Morse
 */
public class A143507 extends BaseTriangle {
  private final HermitePolynomials mPolynomials = new HermitePolynomials();

  /** Construct the sequence. */
  public A143507() {
    super(0, 0, 0, n -> 2 * n + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if ((k & 1) != 0) {
      return Z.ZERO;
    }
    final Polynomial<Z> source = mPolynomials.getValue(n);
    Z total = Z.ZERO;
    for (int j = n & 1; j <= n; j += 2) {
      total = total.add(source.coeff(j).multiply(Binomial.binomial(j, (k - n + j) / 2)));
    }
    return total;
  }
}
