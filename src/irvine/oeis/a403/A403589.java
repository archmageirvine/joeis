package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403589 Number of numbers k &lt; n not dividing n such that n/gcd(n,k) is semiprime.
 * @author Sean A. Irvine
 */
public class A403589 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return Integers.SINGLETON.sumdiv(++mN, d -> Z.valueOf((Functions.BIG_OMEGA.l(d) == 2 ? 1 : 0) * (Functions.PHI.l(d) - 1)));
  }
}

