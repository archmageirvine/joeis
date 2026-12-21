package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403582 Sum of the numbers k in [1..n] such that gcd(n,k) is semiprime.
 * @author Sean A. Irvine
 */
public class A403582 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return Integers.SINGLETON.sumdiv(++mN, d -> Z.valueOf((Functions.BIG_OMEGA.l(d) == 2 ? 1 : 0) * Functions.PHI.l(mN / d))).add(Functions.BIG_OMEGA.l(mN) == 2 ? 1 : 0).multiply(mN).divide2();
  }
}

