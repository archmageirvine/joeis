package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.SquarePartitionCounts;

/**
 * A338621 Triangle read by rows: A(n, k) is the number of partitions of n with "aft" value k (see comments).
 * @author Gregory Morse
 */
public class A338621 extends Sequence0 {

  private final SquarePartitionCounts mCounts = new SquarePartitionCounts();
  private int mN = -1;
  private int mK = 0;
  private int mLast = -1;

  @Override
  public Z next() {
    if (mK > mLast) {
      final int root = Functions.SQRT.i(++mN);
      mLast = mN - root - (root * root == mN ? 0 : 1);
      mK = 0;
    }
    return mCounts.count(mN, mN - mK++);
  }

  /** Construct the sequence. */
  public A338621() {
    super();
  }
}
