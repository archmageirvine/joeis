package irvine.oeis.a088;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088032 Smallest number k such that k^n -1 is divisible by an n-th power. a(n) = A088031(n)^(1/n).
 * @author Sean A. Irvine
 */
public class A088032 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    long k = 1;
    while (true) {
      final Z p = Z.valueOf(++k).pow(mN);
      if (Jaguar.factor(p.subtract(1)).maxExponent() >= mN) {
        return Z.valueOf(k);
      }
    }
  }
}
