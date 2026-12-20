package irvine.oeis.a236;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A236431 Numbers n such that both prime(n)+n and prime(n)-n give a triangular number.
 * @author Georg Fischer
 */
public class A236431 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final Z p = mPrimes.next();
      if (Predicates.TRIANGULAR.is(p.add(++mN)) && Predicates.TRIANGULAR.is(p.subtract(mN))) {
        return Z.valueOf(mN);
      }
    }
  }
}
