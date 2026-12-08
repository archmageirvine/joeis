package irvine.oeis.a161;

import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A161161 Irregular triangle of differences T(n,k) = A083906(n,k) - A083906(n-1,k) of q-Binomial coefficients.
 * @author Gregory Morse
 */
public class A161161 extends BaseTriangle {

  /** Construct the sequence. */
  public A161161() {
    super(1, 1, 0, n -> Math.toIntExact((n + 1L) * (n + 1L) / 4 + 1));
  }

  private final GaussianBinomialPolynomials mCurrent = new GaussianBinomialPolynomials();
  private final GaussianBinomialPolynomials mPrevious = new GaussianBinomialPolynomials();

  @Override
  public Z triangleElement(final int n, final int k) {
    return mCurrent.binaryWords(n, k).subtract(mPrevious.binaryWords(n - 1, k));
  }
}
