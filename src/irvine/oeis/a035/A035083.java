package irvine.oeis.a035;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.DikTransformSequence;

/**
 * A035083 DIK(b)-DIK[ 2 ](b)-b where b is A035082.
 * @author Sean A. Irvine
 */
public class A035083 extends A035082 {

  private final Sequence mDik = new DikTransformSequence(0, new Sequence1() {
    @Override
    public Z next() {
      return mA.coeff(mA.size() - 1);
    }
  }, 0);

  @Override
  public Z next() {
    final Z t = super.next();
    final int n = mA.size() - 1;
    final Z b = mDik.next();
    if (n <= 2) {
      return Z.ZERO;
    }
    Z d2 = (n & 1) == 0 ? mA.coeff(n / 2) : Z.ZERO;
    for (int k = 1; k < n; ++k) {
      d2 = d2.add(mA.coeff(k).multiply(mA.coeff(n - k)));
    }
    return b.subtract(d2.divide2()).subtract(t);
  }
}
