package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a008.A008289;

/**
 * A402707 Irregular triangle read by rows: T(n, k) is the number of k-element subsets of {1, 2, ..., n} whose elements cannot be the side lengths of a nondegenerate k-gon, where n &gt;= 3 and 3 &lt;= k &lt;= floor((1 + sqrt(8*n + 1))/2).
 * @author Gregory Morse
 */
public class A402707 extends Sequence1 {

  private final A008289 mQ = new A008289();
  private int mN = 2;
  private int mK = 2;

  @Override
  public Z next() {
    if (++mK * (mK - 1L) / 2 > mN) {
      ++mN;
      mK = 3;
    }
    Z sum = Z.ZERO;
    for (int j = (int) (mK * (mK - 1L) / 2); j <= mN; ++j) {
      sum = sum.add(mQ.get(j, mK - 1).multiply(mN - j + 1));
    }
    return sum;
  }
}
