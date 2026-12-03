package irvine.oeis.a353;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a252.A252463;
import irvine.oeis.memory.MemorySequence;

/**
 * A353467 a(1) = 1, for n &gt; 1, a(n) = -Sum_{d|n, d&lt;n} a(A252463(n/d)) * a(d).
 * @author Gregory Morse
 */
public class A353467 extends MemorySequence {

  private final MemorySequence mShift = MemorySequence.cachedSequence(new A252463());

  /** Construct the sequence. */
  public A353467() {
    super(1);
  }

  @Override
  protected Z computeNext() {
    final int n = size() + 1;
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int k = d.intValueExact();
      if (k < n) {
        final int shifted = mShift.a(n / k - 1).intValueExact();
        sum = sum.add(a(shifted).multiply(a(k)));
      }
    }
    return sum.negate();
  }
}
