package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A363496 Total number of parity changes within the blocks of all partitions of [n].
 * @author Gregory Morse
 */
public class A363496 extends Sequence0 {

  private Z[] mCounts = {};
  private Z mBell = Z.ONE;
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    // Count partitions where a fixed pair at distance d are consecutive in their block.
    // Excluding one more intervening element subtracts the count with it contracted.
    final Z[] counts = new Z[mN];
    Z sum = Z.ZERO;
    Z t = mBell;
    for (int d = 1; d < mN; ++d) {
      if (d > 1) {
        t = t.subtract(mCounts[d - 1]);
      }
      counts[d] = t;
      mBell = mBell.add(t); // Classify by the predecessor of n, or n alone.
      if ((d & 1) != 0) {
        sum = sum.add(t.multiply(mN - d));
      }
    }
    mCounts = counts;
    return sum;
  }
}
