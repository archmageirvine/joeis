package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A007551 Shifts left when Moebius transformation applied twice.
 * @author Sean A. Irvine
 */
public class A007551 extends Sequence1 {

  private Z mPrev;
  private final Sequence mInput = new Sequence1() {
    @Override
    public Z next() {
      return mPrev;
    }
  };
  private final Sequence mTransform = new MobiusTransformSequence(new MobiusTransformSequence(mInput, 0), 1, Z.ONE);

  @Override
  public Z next() {
    mPrev = mTransform.next();
    return mPrev;
  }
}
