package irvine.oeis.a088;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088167 Number of earlier occurring divisors of n; a(1)=1.
 * @author Gregory Morse
 */
public class A088167 extends Sequence1 {

  private final Map<Z, Long> mCounts = new HashMap<>();
  private long mN;

  @Override
  public Z next() {
    long count = ++mN == 1 ? 1 : 0;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      count += mCounts.getOrDefault(d, 0L);
    }
    final Z res = Z.valueOf(count);
    mCounts.merge(res, 1L, Long::sum);
    return res;
  }
}
