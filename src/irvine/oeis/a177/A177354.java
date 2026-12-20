package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A177354 a(n) is the moment of order n for the density measure 24*x^4*exp(-x)/( (x^4*exp(-x)*Ei(x) - x^3 - x^2 - 2*x - 6)^2 + Pi^2*x^8*exp(-2*x) ) over the interval 0..infinity.
 * @author Georg Fischer
 */
public class A177354 extends CachedSequence {

  /* a(n) = (1/24)*( (n+6)! - 5*(n+5)! - Sum_{i=0..n-1} (n+4-i)!*a(i) ). */

  /** Construct the sequence. */
  public A177354() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z sum = Functions.FACTORIAL.z(n + 6).subtract(Functions.FACTORIAL.z(n + 5).multiply(5));
    for (int i = 0; i < n; ++i) {
      sum = sum.subtract(Functions.FACTORIAL.z(n + 4 - i).multiply(a(i)));
    }
    return sum.divide(24);
  }
}
