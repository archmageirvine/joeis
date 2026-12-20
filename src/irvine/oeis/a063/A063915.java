package irvine.oeis.a063;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A063915 Expansion of g.f. (1 + Sum_{ i &gt;= 0 } 2^i*x^(2^(i+1)-1)) / (1-x)^2.
 * @author Sean A. Irvine
 */
public class A063915 extends CachedSequence {

  /** Construct the sequence. */
  public A063915() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < 0) {
      return Z.ZERO;
    }
    return a(n / 2 - 1).add(a((n + 1) / 2 - 1)).multiply2().add(1);
  }
}
