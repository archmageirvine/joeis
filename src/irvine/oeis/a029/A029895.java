package irvine.oeis.a029;

import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.Sequence0;

/**
 * A029895 Number of partitions of floor(n^2/2) with at most n parts and maximal height n.
 * @author Sean A. Irvine
 */
public class A029895 extends Sequence0 {

  private final GaussianBinomialPolynomials mQ = new GaussianBinomialPolynomials();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mQ.slice(2 * mN, mN, mN * mN / 2);
  }
}
