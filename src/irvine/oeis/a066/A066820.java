package irvine.oeis.a066;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A066820 Integers of the form phi(k^2+1)/k in order of their appearance.
 * @author Sean A. Irvine
 */
public class A066820 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final long n = ++mN * mN + 1;
      final Z phi = Functions.PHI.z(n);
      if (phi.mod(mN) == 0) {
        return phi.divide(mN);
      }
    }
  }
}

