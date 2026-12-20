package irvine.oeis.a353;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;

/**
 * A353467 a(1) = 1, for n &gt; 1, a(n) = -Sum_{d|n, d&lt;n} a(A252463(n/d)) * a(d).
 * @author Gregory Morse
 */
public class A353467 extends CachedSequence {

  private final A252463 mShift = new A252463();

  /** Construct the sequence. */
  public A353467() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int k = d.intValueExact();
      if (k < n) {
        final int shifted = mShift.a(n / k).intValueExact();
        sum = sum.add(a(shifted).multiply(a(k)));
      }
    }
    return sum.negate();
  }
}
