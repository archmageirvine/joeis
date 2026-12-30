package irvine.oeis.a088;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088031 Smallest n-th power k such that k-1 is divisible by an n-th power. Smallest n-th power == 1 (mod some n-th power).
 * @author Sean A. Irvine
 */
public class A088031 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    long k = 1;
    while (true) {
      final Z p = Z.valueOf(++k).pow(mN);
      if (Jaguar.factor(p.subtract(1)).maxExponent() >= mN) {
        return p;
      }
    }
  }
}
