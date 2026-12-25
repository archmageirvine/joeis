package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.ParityBlockCounts;

/**
 * A363073 Number of set partitions of [n] such that each element is contained in a block whose block size parity coincides with the parity of the element.
 * @author Gregory Morse
 */
public class A363073 extends Sequence0 {

  private final ParityBlockCounts mCounts = new ParityBlockCounts();
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.matchingSizes(++mN);
  }
}
