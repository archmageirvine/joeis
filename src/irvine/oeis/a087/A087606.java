package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087606 Smallest k such that n times concatenation of k with itself followed by a 9 is a prime, or 0 if no such number exists.
 * @author Sean A. Irvine
 */
public class A087606 extends Sequence1 {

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
        return Z.valueOf(k);
      }
    }
  }
}
