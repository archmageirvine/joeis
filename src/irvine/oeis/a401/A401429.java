package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a085.A085002;

/**
 * A401429 Layer positions A, B, C = 0, 1, 2 of the close-packed stacking whose cubic and hexagonal layers follow the Fibonacci word, starting A, B.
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
