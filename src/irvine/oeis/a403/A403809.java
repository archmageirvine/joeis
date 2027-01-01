package irvine.oeis.a403;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403809 Number of monic quartic polynomials with integer coefficients and constant term n that have no real roots and are reducible over the integers.
 * @author Sean A. Irvine
 */
public class A403809 extends Sequence1 {

  private long mN = 0;

  private Z k(final Z t) {
    return t.multiply(4).subtract(1).sqrt().multiply2().add(1);
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    final Z n = Z.valueOf(++mN);
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (d.square().compareTo(n) < 0) {
        sum = sum.add(k(d).multiply(k(n.divide(d))));
      }
    }
    if (Predicates.SQUARE.is(mN)) {
      final Z r = Functions.SQRT.z(mN);
      sum = sum.add(Functions.TRIANGULAR.z(k(r)));
    }
    return sum;
  }
}
