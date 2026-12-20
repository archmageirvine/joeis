package irvine.oeis.a005;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005119 Infinitesimal generator of x*(x + 1).
 * @author Sean A. Irvine
 */
public class A005119 extends CachedSequence {

  /** Construct the sequence. */
  public A005119() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    final Z f = Functions.FACTORIAL.z(n - 2);
    Z s = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      s = s.signedAdd((k & 1) == 1, f.multiply(Binomial.binomial(n - k + 1, k + 1)).multiply(a(n - k)).divide(Functions.FACTORIAL.z(n - k - 1)));
    }
    return s;
  }
}
