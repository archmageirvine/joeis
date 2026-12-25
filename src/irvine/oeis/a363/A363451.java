package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.ParityBlockCounts;

/**
 * A363451 Number of partitions of [n] such that the number of blocks containing only odd elements equals the number of blocks containing only even elements.
 * @author Gregory Morse
 */
public class A363451 extends Sequence0 {

  private final ParityBlockCounts mCounts = new ParityBlockCounts();
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.balancedPureBlocks(++mN);
  }
}
