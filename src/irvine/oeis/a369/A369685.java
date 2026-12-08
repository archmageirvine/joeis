package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a359.A359804;

/**
 * A369685 Least common multiple of the first n terms of A359804.
 * @author Gregory Morse
 */
public class A369685 extends Sequence0 {

  private final A359804 mSource = new A359804();
  private Z mLcm = Z.ONE;
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
    } else {
      mLcm = Functions.LCM.z(mLcm, mSource.next());
    }
    return mLcm;
  }
}
