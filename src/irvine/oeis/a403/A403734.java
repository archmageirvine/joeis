package irvine.oeis.a403;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence1;

/**
 * A403734 a(n) is the largest integer k such that every integer from 1 to k is a difference of two positive divisors of 2*n.
 * @author Sean A. Irvine
 */
public class A403734 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final long[] d = ZUtils.toLong(Jaguar.factor(2 * ++mN).divisorsSorted());
    final HashSet<Long> s = new HashSet<>();
    for (final long x : d) {
      for (final long y : d) {
        if (y == x) {
          break;
        }
        s.add(x - y);
      }
    }
    long k = 1;
    while (s.contains(k)) {
      ++k;
    }
    return Z.valueOf(k - 1);
  }
}
