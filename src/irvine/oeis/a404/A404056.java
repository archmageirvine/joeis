package irvine.oeis.a404;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A404056 Number of numbers k in [1..n] such that n/gcd(n,k) is nonprime.
 * @author Sean A. Irvine
 */
public class A404056 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return Z.valueOf(++mN).add(Functions.OMEGA.l(mN)).subtract(Functions.SOPF.z(mN));
  }
}
