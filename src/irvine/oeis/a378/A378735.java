package irvine.oeis.a378;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a005.A005101;

/**
 * A378735 Greatest non-abundant divisor of the n-th abundant number.
 * @author Gregory Morse
 */
public class A378735 extends A005101 {

  @Override
  public Z next() {
    final Z[] d = Jaguar.factor(super.next()).divisorsSorted();
    int k = d.length - 2;
    while (Predicates.ABUNDANT.is(d[k])) {
      --k;
    }
    return d[k];
  }
}
