package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403301 Number of ordered pairs of subsets of a set of 3*n labeled elements, n each of weights -1, 0 and 1, having equal cardinalities and equal sums of weights.
 * @author Gregory Morse
 */
public class A403301 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    // The differences between the three class sizes must be (j, -2j, j).
    Z sum = Z.ZERO;
    for (int j = -mN / 2; j <= mN / 2; ++j) {
      sum = sum.add(Binomial.binomial(2L * mN, mN + j).square().multiply(Binomial.binomial(2L * mN, mN - 2L * j)));
    }
    return sum;
  }
}
