package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402970 Number of binary necklaces of length n with exactly floor((n+1)/3) black beads (turning over not allowed).
 * @author Sean A. Irvine
 */
public class A402970 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final long k = (++mN + 1) / 3;
    return Integers.SINGLETON.sumdiv(Functions.GCD.l(mN, k), d -> Binomial.binomial(mN / d, k / d).multiply(Functions.PHI.l(d))).divide(mN);
  }
}
