package irvine.oeis.a016;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A016054 Numbers k such that (13^k - 1)/12 is prime.
 * @author Sean A. Irvine
 */
public class A016054 extends Sequence1 {

  private Z mA = Z.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      mA = mA.multiply(13);
      if (mA.subtract(1).divide(12).isProbablePrime()) {
        return Z.valueOf(mN);
      }
    }
  }
}
