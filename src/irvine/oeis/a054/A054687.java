package irvine.oeis.a054;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A054687 a(n+1) = 1 + Sum_{k=0..n} binomial(n,k)*a(k)*a(n-k) for n &gt;= 0 with a(0) = 1.
 * @author Sean A. Irvine
 */
public class A054687 extends CachedSequence {

  /** Construct the sequence. */
  public A054687() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z sum = Z.ONE;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n - 1, k).multiply(a(k)).multiply(a(n - 1 - k)));
    }
    return sum;
  }
}
