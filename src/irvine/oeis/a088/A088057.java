package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088057 a(1)= 7, a(n) = least prime obtained by prefixing the digits of a multiple of n to a(n-1).
 * @author Sean A. Irvine
 */
public class A088057 extends Sequence1 {

  private Z mA = Z.SEVEN;
  private long mN = 0;

  @Override
  public Z next() {
    if (++mN > 1) {
      final String s = mA.toString();
      long k = 0;
      while (true) {
        k += mN;
        final Z t = new Z(k + s);
        if (t.isProbablePrime()) {
          mA = t;
          break;
        }
      }
    }
    return mA;
  }
}
