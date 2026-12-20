package irvine.oeis.a056;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A056971 Number of (binary) heaps on n elements.
 * @author Sean A. Irvine
 */
public class A056971 extends CachedSequence {

  private Z f(final int n, final int f) {
    return a(f).multiply(a(n - 1 - f)).multiply(Binomial.binomial(n - 1, f));
  }

  /** Construct the sequence. */
  public A056971() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    final int g = Functions.NEXT_POWER_OF_2.i(n) >>> 1;
    return f(n, Math.min(g - 1, n - g / 2));
  }
}
