package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A005629 Number of achiral trees with n nodes.
 * @author Sean A. Irvine
 */
public class A005629 extends Sequence1 {

  private final A005627 mAchiral = new A005627();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    final Z s2 = (mN & 1) == 0 ? mAchiral.getS(mN / 2) : Z.ZERO;
    final Z s4 = (mN & 3) == 1 ? mAchiral.getS((mN - 1) / 4) : Z.ZERO;
    return mAchiral.a(mN).add(s2).add(s4).divide2();
  }
}
