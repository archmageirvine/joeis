package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A138983 a(n) = (n+1)-th term of the (n+1)-th inverse binomial transform of this sequence for n&gt;=0.
 * @author Gregory Morse
 */
public class A138983 extends CachedSequence {

  /** Construct the sequence. */
  public A138983() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    for (int j = values().size() + getOffset(); j < n; ++j) {
      a(j);
    }
    return n == 0 ? Z.ONE : a(n - 1).subtract(BinomialTransformTerms.weighted(n, -n, k -> k == n ? Z.ZERO : a(k)));
  }
}
