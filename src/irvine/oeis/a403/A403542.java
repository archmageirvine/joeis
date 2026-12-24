package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001175;
import irvine.oeis.a214.A214300;

/**
 * A403542 Numbers k such that lcm(A001175(k), k) divides A214300(k).
 * @author Sean A. Irvine
 */
public class A403542 extends Sequence1 {

  private final Sequence mA = new A001175();
  private final Sequence mB = new A214300();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      if (mB.next().mod(Functions.LCM.z(++mN, mA.next())).isZero()) {
        return Z.valueOf(mN);
      }
    }
  }
}
