package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002110;

/**
 * A243196 Number of primorial numbers &lt; 10^n.
 * @author Gregory Morse
 */
public class A243196 extends Sequence1 {

  private final Sequence mPrimorials = new A002110();
  private Z mPrimorial = mPrimorials.next();
  private Z mLimit = Z.ONE;
  private long mCount = 0;

  @Override
  public Z next() {
    mLimit = mLimit.multiply(10);
    while (mPrimorial.compareTo(mLimit) < 0) {
      ++mCount;
      mPrimorial = mPrimorials.next();
    }
    return Z.valueOf(mCount);
  }
}
