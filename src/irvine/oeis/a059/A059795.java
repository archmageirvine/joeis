package irvine.oeis.a059;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A059795 Numbers k such that k^2 starts with the reverse of k.
 * @author Sean A. Irvine
 */
public class A059795 extends Sequence1 {

  private long mN = -1;

  @Override
  public Z next() {
    while (true) {
      if (++mN == 0 || (mN % 10 != 0 && Z.valueOf(mN).square().toString().startsWith(String.valueOf(Functions.REVERSE.l(mN))))) {
        return Z.valueOf(mN);
      }
    }
  }
}
