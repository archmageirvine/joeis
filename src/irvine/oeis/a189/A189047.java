package irvine.oeis.a189;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001597;

/**
 * A189047 Semiprimes which are one more than a perfect power.
 * @author Gregory Morse
 */
public class A189047 extends Sequence1 {

  private final A001597 mPowers = new A001597();

  @Override
  public Z next() {
    while (true) {
      final Z n = mPowers.next().add(1);
      if (Predicates.SEMIPRIME.is(n)) {
        return n;
      }
    }
  }
}
