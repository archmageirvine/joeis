package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A180110 Numbers m such that A180076(m-2) &lt; A180076(m-1) &lt; A180076(m).
 * @author Gregory Morse
 */
public class A180110 extends Sequence1 {

  private final A180076 mSeq = new A180076();
  private Z mA = mSeq.next();
  private Z mB = mSeq.next();
  private long mN = 1;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final Z c = mSeq.next();
      final boolean increasing = mA.compareTo(mB) < 0 && mB.compareTo(c) < 0;
      mA = mB;
      mB = c;
      if (increasing) {
        return Z.valueOf(mN);
      }
    }
  }
}
