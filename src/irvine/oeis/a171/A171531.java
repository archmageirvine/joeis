package irvine.oeis.a171;

import irvine.math.polynomial.HermitePolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A171531 Irregular triangle read by rows: first row is 1, n-th row (n &gt; 0) consists of the coefficients in the expansion of H(x;n)*(x + 1)^(n - 1)/2^floor(n/2), where H(x;n) is the Hermite polynomial of order n.
 * @author Gregory Morse
 */
public class A171531 extends BaseTriangle {
  private final HermitePolynomials mPolynomials = new HermitePolynomials();

  /** Construct the sequence. */
  public A171531() {
    super(0, 0, 0, n -> Math.max(1, 2 * n));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    final Polynomial<Z> source = mPolynomials.getValue(n);
    Z total = Z.ZERO;
    for (int j = n & 1; j <= n; j += 2) {
      total = total.add(source.coeff(j).multiply(Binomial.binomial(n - 1, k - j)));
    }
    return total.shiftRight(n / 2);
  }
}
