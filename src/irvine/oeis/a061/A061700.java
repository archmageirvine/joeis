package irvine.oeis.a061;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A061700 Generalized Bell numbers.
 * @author Sean A. Irvine
 */
public class A061700 extends CachedSequence {

  /** Construct the sequence. */
  public A061700() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0 || n == 3) {
      return Z.ONE;
    }
    if (n <= 2) {
      return Z.ZERO;
    }
    return Integers.SINGLETON.sum(0, n - 3, k -> Binomial.binomial(n - 1, k).multiply(Binomial.binomial(n, k).square()).multiply(a(k)));
  }
}
