package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000720;

/**
 * A403750 Numbers k such that sigma(k) = phi(k) + pi(k) + omega(k)^4.
 * @author Sean A. Irvine
 */
public class A403750 extends Sequence1 {

  private final Sequence mPi = new A000720();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      if (Functions.SIGMA1.z(++mN).equals(mPi.next().add(Functions.PHI.l(mN)).add(Functions.OMEGA.z(mN).pow(4)))) {
        return Z.valueOf(mN);
      }
    }
  }
}
