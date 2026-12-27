package irvine.oeis.a403;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403651 Lexicographically earliest increasing sequence of positive integers with a(1)=1, a(2)=2 such that no term equals -2*a(k) + 2*a(k+1) + 2*a(k+2) for any k &gt;= 1.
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
