package irvine.oeis.a369;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A369686 LCM-transform of A359804 (see Comment and links).
 * @author Gregory Morse
 */
public class A369686 extends Sequence1 {

  private final A369685 mSource = new A369685();
  private Z mPrevious = mSource.next();

  @Override
  public Z next() {
    final Z t = mSource.next();
    final Z ratio = t.divide(mPrevious);
    mPrevious = t;
    return ratio;
  }
}
