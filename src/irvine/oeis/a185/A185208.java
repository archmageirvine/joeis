package irvine.oeis.a185;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A185208 Numbers having no divisors d &gt; 1 such that d + 1 are prime powers.
 * @author Gregory Morse
 */
public class A185208 extends Sequence1 {

  private long mN = 0;

  private boolean isOk(final long n) {
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!Z.ONE.equals(d) && Predicates.PRIME_POWER.is(d.add(1))) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (!isOk(++mN)) {
      // Skip.
    }
    return Z.valueOf(mN);
  }
}
