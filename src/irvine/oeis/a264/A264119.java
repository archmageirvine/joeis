package irvine.oeis.a264;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a003.A003842;
import irvine.oeis.transform.RunLengthTransform;

/**
 * A264119 Look and say for Fibonacci word A003842.
 * @author Gregory Morse
 */
public class A264119 extends Sequence0 {

  private final RunLengthTransform mRuns = new RunLengthTransform(new A003842());
  private boolean mCount = false;
  private Z mDigit = Z.TWO;

  @Override
  public Z next() {
    mCount = !mCount;
    if (mCount) {
      return mRuns.next();
    }
    mDigit = Z.THREE.subtract(mDigit);
    return mDigit;
  }
}
