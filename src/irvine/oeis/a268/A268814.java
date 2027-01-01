package irvine.oeis.a268;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A268814 Number of purely crossing partitions of [n].
 * @author Gregory Morse
 */
public class A268814 extends Sequence0 {

  private final A268815 mSeq = new A268815();
  private Z mPrev = Z.ZERO;

  @Override
  public Z next() {
    mPrev = mSeq.next().subtract(mPrev);
    return mPrev;
  }
}
