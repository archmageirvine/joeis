package irvine.oeis.a008;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.GaussianBinomialPolynomials;

/**
 * A008967 Coefficients of Gaussian polynomials q_binomial(n-2, 2). Also triangle of distribution of rank sums: Wilcoxon's statistic. Irregular triangle read by rows.
 * @author Sean A. Irvine
 */
public class A008967 extends AbstractSequence {

  private final GaussianBinomialPolynomials mQ = new GaussianBinomialPolynomials();
  private int mN = 2;
  private int mK = -1;

  /** Construct the sequence. */
  public A008967() {
    super(4);
  }

  @Override
  public Z next() {
    if (++mK > 2 * (mN - 2)) {
      ++mN;
      mK = 0;
    }
    return mQ.slice(mN, 2, mK);
  }
}
