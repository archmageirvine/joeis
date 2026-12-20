package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A005628 Number of chiral planted trees with n nodes.
 * @author Sean A. Irvine
 */
public class A005628 extends Sequence0 {

  private final A005627 mAchiral = new A005627();
  private int mN = -1;

  @Override
  public Z next() {
    return mAchiral.getS(++mN).subtract(mAchiral.next());
  }
}
