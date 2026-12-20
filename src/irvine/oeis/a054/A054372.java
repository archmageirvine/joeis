package irvine.oeis.a054;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A054372 Table of resultants for cyclotomic polynomials phi_k(x) and phi_n(x).
 * @author Sean A. Irvine
 */
public class A054372 extends Sequence1 {

  private int mN = 0;
  private int mM = 0;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    if (mN == mM) {
      return Z.ZERO;
    }
    // A nonunit resultant occurs exactly for a prime-power quotient.
    final int q = mN / mM;
    return mN % mM == 0 && Predicates.PRIME_POWER.is(q) ? Functions.LPF.z(q).pow(Functions.PHI.l(mM)) : Z.ONE;
  }
}
