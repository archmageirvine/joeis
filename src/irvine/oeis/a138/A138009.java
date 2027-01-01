package irvine.oeis.a138;

import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A138009 a(n) = number of positive integers k, k &lt;= n, where d(k) &gt;= d(n); d(n) = number of positive divisors of n.
 * @author Gregory Morse
 */
public class A138009 extends Sequence1 {

  private final TreeMap<Long, Long> mCounts = new TreeMap<>();
  private long mN;

  @Override
  public Z next() {
    final long tau = Functions.SIGMA0.l(++mN);
    mCounts.merge(tau, 1L, Long::sum);
    long sum = 0;
    for (final long count : mCounts.tailMap(tau).values()) {
      sum += count;
    }
    return Z.valueOf(sum);
  }
}
