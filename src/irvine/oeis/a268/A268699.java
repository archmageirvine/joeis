package irvine.oeis.a268;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A268699 Total number of sequences with c_j copies of j and longest increasing subsequence of length k summed over all compositions [c_1, c_2, ..., c_k] of n.
 * @author Gregory Morse
 */
public class A268699 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      // Before completing the subsequence 1,...,k, each skipped letter has k-1 choices.
      for (int j = 0; j <= mN - k; ++j) {
        sum = sum.add(Binomial.binomial(k + j - 1, j).multiply(Z.valueOf(k - 1).pow(j)).multiply(Z.valueOf(k).pow(mN - k - j)));
      }
    }
    return sum;
  }
}
