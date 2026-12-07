package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087607 Primes arising in A087606, or 0 if A087606(k) = 0.
 * @author Sean A. Irvine
 */
public class A087607 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN % 3 == 0) {
      return Z.ZERO;
    }
    long k = 0;
    while (true) {
      final Z t = new Z(String.valueOf(++k).repeat(mN) + "9");
      if (t.isProbablePrime()) {
        return t;
      }
    }
  }
}
