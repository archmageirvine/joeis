package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.transform.HyperbinomialTransformTerms;

/**
 * A089459 Shifts 2 places left under the hyperbinomial transform.
 * @author Gregory Morse
 */
public class A089459 extends CachedSequence {

  /** Construct the sequence. */
  public A089459() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int target = index.intValueExact();
    for (int j = values().size() + getOffset(); j < target; ++j) {
      a(j);
    }
    final long n = target;
    return n < 2 ? Z.ONE : HyperbinomialTransformTerms.term(n - 2, 1, this::a);
  }
}
