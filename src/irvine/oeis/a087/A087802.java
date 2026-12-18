package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087802 a(n) = Sum_{d|n, d nonprime} mu(d), where mu = A008683.
 * @author Sean A. Irvine
 */
public class A087802 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return Integers.SINGLETON.sumdiv(++mN, d -> Predicates.PRIME.is(d) ? Z.ZERO : Functions.MOBIUS.z(d));
  }
}
