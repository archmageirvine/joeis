package irvine.oeis.a056;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001187;

/**
 * A056066 Expansion of log( dC(x)/dx ), C(x) = e.g.f. for labeled connected graphs (A001187).
 * @author Sean A. Irvine
 */
public class A056066 extends CachedSequence {

  private final DirectSequence mB = DirectSequence.create(new A001187());

  /** Construct the sequence. */
  public A056066() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    Z s = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      s = s.add(Binomial.binomial(n, k).multiply(k).multiply(mB.a(n + 1 - k)).multiply(a(k)));
    }
    return mB.a(n + 1).subtract(s.divide(n));
  }
}
