package irvine.oeis.a033;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A033868 Numbers k such that 7*k - 11 is prime.
 * @author Sean A. Irvine
 */
public class A033868 extends Sequence1 {

  private Z mN = Z.valueOf(-11);

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(14);
      if (mN.isProbablePrime()) {
        return mN.add(11).divide(7);
      }
    }
  }
}
