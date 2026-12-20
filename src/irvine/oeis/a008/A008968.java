package irvine.oeis.a008;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.GaussianBinomialPolynomials;

/**
 * A008968 Triangle of distribution of rank sums: Wilcoxon's statistic.
 * @author Sean A. Irvine
 */
public class A008968 extends AbstractSequence {

  private final GaussianBinomialPolynomials mQ = new GaussianBinomialPolynomials();
  private int mN = 6;
  private int mK = -1;

  /** Construct the sequence. */
  public A008968() {
    super(6);
  }

  @Override
  public Z next() {
    if (++mK > 3 * (mN - 3)) {
      ++mN;
      mK = 0;
    }
    return mQ.slice(mN, 3, mK);
  }
}
