package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088062 a(1) = 2; thereafter a(n) = smallest number of copies of (the decimal expansion of) n that are needed to prefix A088061(n-1) with in order to get a prime (the prime being A088061(n)).
 * @author Sean A. Irvine
 */
public class A088062 extends Sequence1 {

  private Z mA = Z.valueOf(11);
  private long mN = 0;

  @Override
  public Z next() {
    if (++mN > 1) {
      final String s = mA.toString();
      final StringBuilder sb = new StringBuilder();
      long k = 0;
      while (true) {
        ++k;
        sb.append(mN);
        final Z t = new Z(sb + s);
        if (t.isProbablePrime()) {
          mA = t;
          return Z.valueOf(k);
        }
      }
    }
    return Z.TWO;
  }
}
