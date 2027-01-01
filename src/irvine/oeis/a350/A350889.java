package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a026.A026820;

/**
 * A350889 Triangle T(n,k), n &gt;= 1, 1 &lt;= k &lt;= n, read by rows, where T(n,k) is the number of partitions of n such that k*(smallest part) = (number of parts).
 * @author Gregory Morse
 */
public class A350889 extends Sequence1 {

  private final A026820 mBounded = new A026820();
  private int mN;
  private int mK;

  protected int length(final int j, final int k) {
    return j * k;
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    Z sum = Z.ZERO;
    for (int j = 1; j <= mN / mK / j; ++j) {
      // Subtract the smallest part from every part. At least one zero remains.
      final int rest = mN - j * mK * j;
      final int len = length(j, mK);
      if (rest == 0 || len > 1) {
        sum = sum.add(rest == 0 ? Z.ONE : mBounded.a(rest, len - 1));
      }
    }
    return sum;
  }
}
