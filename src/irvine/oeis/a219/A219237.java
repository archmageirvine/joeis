package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A219237 Triangle of coefficients of the Gauss polynomials [n+4,4]_q (q-binomials).
 * @author Gregory Morse
 */
public class A219237 extends BaseTriangle {

  /** Construct the sequence. */
  public A219237() {
    super(0, 0, 0, n -> 4 * n + 1);
  }

  private final GaussianBinomialPolynomials mBinomial = new GaussianBinomialPolynomials();

  @Override
  public Z triangleElement(final int n, final int k) {
    return mBinomial.slice(n + 4, 4, k);
  }
}
