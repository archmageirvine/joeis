package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.InverseEulerTransform;

/**
 * A038071 Shifts left under inverse Euler transform.
 * @author Sean A. Irvine
 */
public class A038071 extends Sequence1 {

  private Z mLast;
  private final InverseEulerTransform mTransform = new InverseEulerTransform(new LambdaSequence(1, k -> mLast));

  @Override
  public Z next() {
    mLast = mLast == null ? Z.ONE : mTransform.next();
    return mLast;
  }
}
