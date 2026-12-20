package irvine.oeis.a063;

import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.Sequence0;

/**
 * A063075 Number of partitions of 2n^2 whose Ferrers-plot fits within a 2n X 2n box and cover an n X n box; number of ways to cut a 2n X 2n chessboard into two equal-area pieces along a non-descending line from lower left to upper right and passing through the center.
 * @author Sean A. Irvine
 */
public class A063075 extends Sequence0 {

  private final GaussianBinomialPolynomials mQ = new GaussianBinomialPolynomials();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mQ.squareSum(2 * mN, mN);
  }
}
