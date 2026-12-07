package irvine.oeis.a402;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402645 Number of bases in which the n-th hexagonal number is a two-digit repdigit.
 * @author Sean A. Irvine
 */
public class A402645 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Z h = Z.valueOf(2 * ++mN - 1).multiply(mN);
    long cnt = 0;
    for (final Z d : Jaguar.factor(h).divisors()) {
      if (d.multiply(d.add(1)).compareTo(h) < 0) {
        ++cnt;
      }
    }
    return Z.valueOf(cnt);
  }
}
