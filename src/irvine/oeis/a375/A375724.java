package irvine.oeis.a375;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A375724 a(n) is the first Smith number with at least n digits.
 * @author Gregory Morse
 */
public class A375724 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    Z k = Z.TEN.pow(mN++);
    while (!Predicates.SMITH.is(k)) {
      k = k.add(1);
    }
    return k;
  }
}
