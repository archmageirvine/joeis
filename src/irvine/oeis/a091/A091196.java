package irvine.oeis.a091;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a005.A005101;

/**
 * A091196 Smallest abundant divisor of n-th abundant number.
 * @author Gregory Morse
 */
public class A091196 extends A005101 {

  @Override
  public Z next() {
    final Z n = super.next();
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (Predicates.ABUNDANT.is(d)) {
        return d;
      }
    }
    throw new IllegalStateException();
  }
}
