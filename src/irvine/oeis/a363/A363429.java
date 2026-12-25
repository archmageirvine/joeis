package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.ParityBlockCounts;

/**
 * A363429 Number of set partitions of [n] such that each block has at most one even element.
 * @author Gregory Morse
 */
public class A363429 extends Sequence0 {

  private final ParityBlockCounts mCounts = new ParityBlockCounts();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mCounts.separate(mN - mN / 2, mN / 2);
  }
}
