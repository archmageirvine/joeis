package irvine.oeis.a035;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.BikTransformSequence;

/**
 * A035084 BIK(b)-b where b is A035082.
 * @author Sean A. Irvine
 */
public class A035084 extends A035082 {

  private final Sequence mBik = new BikTransformSequence(0, new Sequence1() {
    @Override
    public Z next() {
      return mA.coeff(mA.size() - 1);
    }
  }, 0);

  @Override
  public Z next() {
    final Z t = super.next();
    final Z b = mBik.next();
    return mA.size() == 1 ? Z.ZERO : b.subtract(t);
  }
}
