package irvine.oeis.a055;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A055788 Number of symmetric types of (5,2n)-hypergraphs under action of complementing group C(5,2).
 * @author Sean A. Irvine
 */
public class A055788 extends Sequence0 {

  private static final int[][] GF = {
    {62, 1, 16},
    {-310, 2, 8},
    {1240, 4, 4},
    {-1984, 8, 2},
    {1024, 16, 1}
  };
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (final int[] t : GF) {
      if (mN % t[1] == 0) {
        sum = sum.add(Binomial.binomial(mN / t[1] + t[2] - 1L, t[2] - 1).multiply(t[0]));
      }
    }
    return sum.divide(32);
  }
}
