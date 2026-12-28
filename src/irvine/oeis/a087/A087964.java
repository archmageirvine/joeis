package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087964 a(n) is the least prime p such that exponent of highest power of 2 dividing 3p+1 equals n.
 * @author Sean A. Irvine
 */
public class A087964 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Z t = Z.ONE.shiftLeft(++mN);
    long m = 1 + 4 * (mN & 1);
    while (true) {
      final Z p = t.multiply(m).subtract(1).divide(3);
      if (p.isProbablePrime()) {
        return p;
      }
      m += 6;
    }
  }
}
