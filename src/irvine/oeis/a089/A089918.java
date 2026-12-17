package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A089918 (n+1)*a(n) equals the (n+1)-th term of the n-th binomial transform of this sequence.
 * @author Gregory Morse
 */
public class A089918 extends CachedSequence {

  /** Construct the sequence. */
  public A089918() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    for (int j = values().size() + getOffset(); j < n; ++j) {
      a(j);
    }
    return n == 0 ? Z.ONE : BinomialTransformTerms.weighted(n, n, k -> k == n ? Z.ZERO : a(k)).divide(n);
  }
}
