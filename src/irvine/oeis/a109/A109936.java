package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A109936 Composite numbers between largest n-digit prime and the smallest (n+1) digit prime.
 * @author Gregory Morse
 */
public class A109936 extends Sequence1 {

  private Z mK;
  private Z mEnd;
  private Z mPower = Z.ONE;

  @Override
  public Z next() {
    if (mK == null || mK.add(1).equals(mEnd)) {
      mPower = mPower.multiply(10);
      mK = Functions.PREV_PRIME.z(mPower);
      mEnd = Functions.NEXT_PRIME.z(mPower);
    }
    mK = mK.add(1);
    return mK;
  }
}
