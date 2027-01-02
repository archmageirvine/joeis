package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088061 a(1) = 11, a(n) = smallest prime obtained by starting with a(n-1) and prefixing it with one or more copies of (the decimal expansion of) n.
 * @author Sean A. Irvine
 */
public class A088061 extends Sequence1 {

  private Z mA = Z.valueOf(11);
  private long mN = 0;

  @Override
  public Z next() {
    if (++mN > 1) {
      final String s = mA.toString();
      final StringBuilder sb = new StringBuilder();
      while (true) {
        sb.append(mN);
        final Z t = new Z(sb + s);
        if (t.isProbablePrime()) {
          mA = t;
          break;
        }
      }
    }
    return mA;
  }
}
