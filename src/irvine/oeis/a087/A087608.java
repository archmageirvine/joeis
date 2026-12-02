package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087608 Primes arising in A087605, or 0 if A087605(n) = 0.
 * @author Sean A. Irvine
 */
public class A087608 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN % 42 == 0) {
      return Z.ZERO;
    }
    long k = 0;
    while (true) {
      final Z t = new Z(String.valueOf(++k).repeat(mN) + "7");
      if (t.isProbablePrime()) {
        return t;
      }
    }
  }
}
