package irvine.oeis.a386;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A386369 a(1) = 0, and for any n &gt; 1, a(n) is the largest k &lt; n such that a(1) + ... + a(k) is a square number.
 * @author Gregory Morse
 */
public class A386369 extends Sequence1 {

  private long mN = 0;
  private Z mLast = Z.ZERO;
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    ++mN;
    final Z t = mLast;
    mSum = mSum.add(t);
    if (mSum.isSquare()) {
      mLast = Z.valueOf(mN);
    }
    return t;
  }
}
