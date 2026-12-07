package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A107286 a(0) = 0; for n&gt;0, minimal prime factor of n, or 1 if n is 1 or a prime.
 * @author Sean A. Irvine
 */
public class A107286 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ZERO : mN == 1 ? Z.ONE : Predicates.PRIME.is(mN) ? Z.ONE : Functions.LPF.z(mN);
  }
}

