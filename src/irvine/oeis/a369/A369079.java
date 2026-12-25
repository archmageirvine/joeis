package irvine.oeis.a369;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.ParityBlockCounts;

/**
 * A369079 Number of partitions of [n] such that the element sum of each block is odd.
 * @author Gregory Morse
 */
public class A369079 extends Sequence0 {

  private final ParityBlockCounts mCounts = new ParityBlockCounts();
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.oddBlockSums(++mN);
  }
}
