package irvine.oeis.a402;

import java.util.HashMap;

import irvine.math.LongUtils;
import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402856 allocated for Sajid Khan Hussain.
 * @author Sean A. Irvine
 */
public class A402856 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final long lim = CR.valueOf(++mN).exp().multiply(4).toZ().longValueExact() + 100;
    final HashMap<Long, Long> counts = new HashMap<>();
    for (long p = 2, k = 1; p < lim; p = Functions.NEXT_PRIME.l(p), ++k) {
      counts.merge(mN * k - p, 1L, Long::sum);
    }
    return Z.valueOf(LongUtils.max(counts.values()));
  }
}
