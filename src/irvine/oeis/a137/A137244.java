package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000142;

/**
 * A137244 a(n) = lcm_{k=0..n} (k! + 1).
 * @author Gregory Morse
 */
public class A137244 extends Sequence0 {

  private final A000142 mSeq = new A000142();
  private Z mLcm = Z.ONE;

  @Override
  public Z next() {
    mLcm = mLcm.lcm(mSeq.next().add(1));
    return mLcm;
  }
}
