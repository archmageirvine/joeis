package irvine.oeis.a400;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence1;

/**
 * A400007 One-sided divisor diversity of n: maximum length J of a chain of factorizations j*n = d(j)*e(j) (j = 1..J) with d(1) &gt;= 2, e(1) &gt;= 1, d(j+1) &gt;= d(j) + 2 and e(j+1) &gt;= e(j) + 1.
 * @author Sean A. Irvine
 */
public class A400007 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    List<Long> r = new ArrayList<>();
    for (final Z dd : Jaguar.factor(mN).divisors()) {
      final long d = dd.longValue();
      if (d >= 2) {
        r.add(d);
      }
    }
    long j = 0;
    while (!r.isEmpty()) {
      ++j;
      final long n = (j + 1) * mN;
      final long[] div = ZUtils.toLong(Jaguar.factor(n).divisors());
      final List<Long> rn = new ArrayList<>();
      for (final long x : r) {
        final long e = (j * mN) / x;
        final long u = n / (e + 1);
        for (final long y : div) {
          if (x + 2 <= y && y <= u) {
            rn.add(y);
          }
        }
      }
      r = rn;
    }
    return Z.valueOf(j);
  }
}
