package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.Sequence0;

/**
 * A001977 Number of partitions of 3n into n parts from the set {0, 1, ..., 6} (repetitions admissible).
 * @author Sean A. Irvine
 */
public class A001977 extends Sequence0 {

  private final GaussianBinomialPolynomials mQ = new GaussianBinomialPolynomials();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mQ.slice(mN + 6, 6, 3 * mN);
  }
}
