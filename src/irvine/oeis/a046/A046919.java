package irvine.oeis.a046;

import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.Sequence3;

/**
 * A046919 Maximal coefficient of polynomial p(n), with p(3)=1, p(n) = (1 - t^(2*n - 4))*(1 - t^(2*n - 3))*p(n - 1)/((1 - t^(n - 3))*(1 - t^n)).
 * @author Sean A. Irvine
 */
public class A046919 extends Sequence3 {

  private final GaussianBinomialPolynomials mQ = new GaussianBinomialPolynomials();
  private int mN = 2;

  @Override
  public Z next() {
    ++mN;
    // Gaussian binomial coefficients are symmetric and unimodal.
    return mQ.slice(2 * mN - 3, mN - 3, mN * (mN - 3) / 2);
  }
}
