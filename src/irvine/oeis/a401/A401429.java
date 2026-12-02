package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a085.A085002;

/**
 * A401429 allocated for James Baker.
 * @author Sean A. Irvine
 */
public class A401429 extends Sequence0 {

  private final Sequence mA = new A085002();
  private long mN = -1;
  private Z mSum = Z.NEG_ONE;

  @Override
  public Z next() {
    mSum = mSum.add(mA.next());
    return mSum.multiply2().subtract(++mN).mod(Z.THREE);
  }
}
