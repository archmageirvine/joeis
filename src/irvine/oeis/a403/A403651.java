package irvine.oeis.a403;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403651 allocated for Hoang Xuan Thanh.
 * @author Sean A. Irvine
 */
public class A403651 extends Sequence1 {

  private final HashSet<Z> mSeen = new HashSet<>();
  private Z mA = null;
  private Z mB = null;

  @Override
  public Z next() {
    if (mB == null) {
      if (mA == null) {
        mA = Z.ONE;
        return Z.ONE;
      }
      mB = Z.TWO;
      return Z.TWO;
    }
    Z t = mB;
    while (true) {
      t = t.add(1);
      if (!mSeen.contains(t)) {
        mSeen.add(mB.multiply2().subtract(mA.multiply2()).add(t.multiply2()));
        mA = mB;
        mB = t;
        return t;
      }
    }
  }
}
