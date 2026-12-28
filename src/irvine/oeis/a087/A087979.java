package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087979 a(n) = Min {x : sigma(x) = phi(n*x), x is not a prime}, least nonprime solutions to sigma(x) = phi(n*x).
 * @author Sean A. Irvine
 */
public class A087979 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long m = 0;
    while (true) {
      if (!Predicates.PRIME.is(++m) && Functions.SIGMA1.l(m) == Functions.PHI.l(mN * m)) {
        return Z.valueOf(m);
      }
    }
  }
}

