package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence2;

/**
 * A001624 Related to Latin rectangles.
 * @author Sean A. Irvine
 */
public class A001624 extends Sequence2 {

  private final Sequence mDelta = new A001626().skip(1);
  private final Sequence mEpsilon = new A001627().skip(1);
  private Z mD = mDelta.next();
  private Z mBeta = Z.ONE;
  private Z mNextGamma = Z.TWO;
  protected Z mGamma;
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN > 0) {
      final Z prev = mD;
      mD = mDelta.next();
      final Z e = mEpsilon.next();
      mGamma = mNextGamma;
      mNextGamma = mD.add(e.multiply2()).add(mBeta.multiply(2L * mN));
      mBeta = mD.add(prev).add(e).add(mBeta.add(mGamma).multiply(mN));
    }
    return mBeta;
  }
}
