package irvine.oeis.a402;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402953 a(n) = n * k, where k is the least positive integer such that A033677(n * k) = n.
 * @author Sean A. Irvine
 */
public class A402953 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    long m = ++mN;
    while (true) {
      for (final Z dd : Jaguar.factor(m).divisorsSorted()) {
        final long d = dd.longValue();
        if (d * d >= m) {
          if (d == mN) {
            return Z.valueOf(m);
          }
          break;
        }
      }
      ++m;
    }
  }
}
