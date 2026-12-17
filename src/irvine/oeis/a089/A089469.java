package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A089469 a(n+1) = the n-th term of the n-th binomial transform.
 * @author Gregory Morse
 */
public class A089469 extends CachedSequence {

  /** Construct the sequence. */
  public A089469() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int target = index.intValueExact();
    for (int j = values().size() + getOffset(); j < target; ++j) {
      a(j);
    }
    final long n = target - 1L;
    return n < 0 ? Z.ONE : BinomialTransformTerms.weighted(n, n, this::a);
  }
}
