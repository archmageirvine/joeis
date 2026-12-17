package irvine.oeis.a005;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.Conjectural;

/**
 * A005158 Number of alternating sign n X n matrices invariant under a half-turn.
 * @author Sean A. Irvine
 */
public class A005158 extends CachedSequence implements Conjectural {

  /** Construct the sequence. */
  public A005158() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    for (int j = values().size() + getOffset(); j < n; ++j) {
      a(j);
    }
    if (n == 1) {
      return Z.ONE;
    }
    if ((n & 1) == 1) {
      return a(n - 1).multiply(Binomial.binomial(3L * (n - 1) / 2, (n - 1) / 2)).divide(Binomial.binomial(n - 1, (n - 1) / 2));
    } else {
      return a(n - 1).multiply(4).multiply(Binomial.binomial(3L * n / 2, n / 2)).divide(3).divide(Binomial.binomial(n, n / 2));
    }
  }
}
