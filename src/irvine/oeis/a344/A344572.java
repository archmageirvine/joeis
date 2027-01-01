package irvine.oeis.a344;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a022.A022559;
import irvine.oeis.memory.MemorySequence;

/**
 * A344572 a(n) = Sum_{d|n} Omega(d!).
 * @author Gregory Morse
 */
public class A344572 extends Sequence1 {

  private final MemorySequence mOmega = MemorySequence.cachedSequence(new A022559());
  private long mN = 0;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      sum = sum.add(mOmega.a(d));
    }
    return sum;
  }
}
