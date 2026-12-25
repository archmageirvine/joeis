package irvine.oeis.a139;

import irvine.math.polynomial.HermitePolynomials;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A139158 Triangle a(n,k) of the expansion coefficients of the Hermite polynomial 2*H(n/2,x) if n even, of H((n-1)/2,x)+H((n+1)/2,x) if n odd.
 * @author Gregory Morse
 */
public class A139158 extends BaseTriangle {
  private final HermitePolynomials mPolynomials = new HermitePolynomials();

  /** Construct the sequence. */
  public A139158() {
    super(0, 0, 0, n -> (n + 1) / 2 + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final Z left = mPolynomials.getValue(n / 2).coeff(k);
    return (n & 1) == 0 ? left.multiply2() : left.add(mPolynomials.getValue(n / 2 + 1).coeff(k));
  }
}
