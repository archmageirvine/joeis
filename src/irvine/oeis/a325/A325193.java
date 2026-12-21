package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.SquarePartitionCounts;

/**
 * A325193 Number of integer partitions whose sum plus co-rank is n, where co-rank is maximum of length and largest part.
 * @author Gregory Morse
 */
public class A325193 extends Sequence0 {

  private final SquarePartitionCounts mCounts = new SquarePartitionCounts();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = (mN + 1) / 2; k <= mN; ++k) {
      sum = sum.add(mCounts.count(k, mN - k));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A325193() {
    super();
  }
}
