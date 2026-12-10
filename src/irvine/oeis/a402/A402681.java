package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402681 Number of Brazilian representations of n having at least three digits (repdigits in bases b &gt;= 2); denoted by beta"(n).
 * @author Sean A. Irvine
 */
public class A402681 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    if (++mN <= 2) {
      return Z.ZERO;
    }
    long count = 0;
    for (long b = 2; b <= mN - 2; ++b) {
      if (Predicates.REPDIGIT.is(b, mN)) {
        ++count;
      }
    }
    final long tau = Functions.SIGMA0.l(mN);
    final long s = 4L * mN + 1;
    final long sqrtN = Functions.SQRT.l(mN);
    final long sqrtS = Functions.SQRT.l(s);
    final int correction;
    if (sqrtN * sqrtN == mN) {
      correction = 3;
    } else if (sqrtS * sqrtS == s) {
      correction = 4;
    } else {
      correction = 2;
    }
    return Z.valueOf(count - (tau - correction) / 2);
  }
}
