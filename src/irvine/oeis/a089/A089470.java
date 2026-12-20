package irvine.oeis.a089;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.transform.HyperbinomialTransformTerms;

/**
 * A089470 Self-convolution of this sequence is equal to its hyperbinomial transform and results in A089471.
 * @author Gregory Morse
 */
public class A089470 extends CachedSequence {

  /** Construct the sequence. */
  public A089470() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final long n = index.longValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    // The full ordinary self-convolution includes both endpoint terms.
    final Z convolution = Integers.SINGLETON.sum(1, n - 1, k -> a(k).multiply(a(n - k)));
    return HyperbinomialTransformTerms.term(n, 1, k -> k == n ? Z.ZERO : a(k)).subtract(convolution);
  }
}
