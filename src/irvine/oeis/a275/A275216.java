package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.Sequence0;

/**
 * A275216 Triangle read by rows, coefficients of the q-binomials (Gaussian binomial coefficients).
 * @author Gregory Morse
 */
public class A275216 extends Sequence0 {

  /** Construct the sequence. */
  public A275216() {
    super();
  }

  private final GaussianBinomialPolynomials mBinomial = new GaussianBinomialPolynomials();
  private int mN = 0;
  private int mK = 0;
  private int mExponent = -1;

  @Override
  public Z next() {
    if (++mExponent > (long) mK * (mN - mK)) {
      mExponent = 0;
      if (++mK > mN) {
        mK = 0;
        ++mN;
      }
    }
    return mBinomial.slice(mN, mK, mExponent);
  }
}
