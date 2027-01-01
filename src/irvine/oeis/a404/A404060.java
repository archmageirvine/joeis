package irvine.oeis.a404;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A404060 allocated for Wesley Ivan Hurt.
 * @author Sean A. Irvine
 */
public class A404060 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      if (!Predicates.PRIME.is(mN / d.longValue())) {
        sum = sum.add(d);
      }
    }
    return sum;
  }
}
