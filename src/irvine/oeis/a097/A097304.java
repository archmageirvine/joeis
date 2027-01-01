package irvine.oeis.a097;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a008.A008284;

/**
 * A097304 Triangle of numbers of partitions of n with m parts which are all odd.
 * @author Gregory Morse
 */
public class A097304 extends Sequence1 {

  private final A008284 mParts = new A008284();
  private long mRow;
  private long mCol;

  @Override
  public Z next() {
    if (++mCol > mRow) {
      ++mRow;
      mCol = 1;
    }
    return ((mRow - mCol) & 1) == 0 ? mParts.a((mRow + mCol) / 2, mCol) : Z.ZERO;
  }
}
