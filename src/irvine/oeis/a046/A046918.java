package irvine.oeis.a046;

import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.Sequence3;

/**
 * A046918 Triangle of coefficients of polynomials p(n), with p(3)=1, p(n) = (1 - t^(2*n - 4))*(1 - t^(2*n - 3))*p(n - 1)/((1 - t^(n - 3))*(1 - t^n)).
 * @author Sean A. Irvine
 */
public class A046918 extends Sequence3 {

  private final GaussianBinomialPolynomials mQ = new GaussianBinomialPolynomials();
  private int mN = 3;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > mN * (mN - 3)) {
      ++mN;
      mK = 0;
    }
    return mQ.slice(2 * mN - 3, mN - 3, mK);
  }
}
