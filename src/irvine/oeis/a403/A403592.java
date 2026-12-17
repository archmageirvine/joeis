package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403592 Sum of the numbers k &lt; n not dividing n such that n/gcd(n,k) is semiprime.
 * @author Sean A. Irvine
 */
public class A403592 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return Integers.SINGLETON.sumdiv(++mN, d -> Z.valueOf((Functions.BIG_OMEGA.l(d) == 2 ? 1 : 0) * (mN * Functions.PHI.l(d) / 2 - mN / d)));
  }
}

