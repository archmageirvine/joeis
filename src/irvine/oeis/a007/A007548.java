package irvine.oeis.a007;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A007548 Shifts 3 places left under exponentiation.
 * @author Sean A. Irvine
 */
public class A007548 extends CachedSequence {

  /** Construct the sequence. */
  public A007548() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 3) {
      return Z.ONE;
    }
    Z sum = a(n - 3);
    for (int k = 1; k < n - 3; ++k) {
      sum = sum.add(Binomial.binomial(n - 4, k - 1).multiply(a(k)).multiply(a(n - k)));
    }
    return sum;
  }
}
