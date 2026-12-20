package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.transform.BinomialTransformTerms.Parity;

/**
 * A101910 A fractal sequence such that a(n) = A101911(A000120(n-1)) for n&gt;0, where A101911 is the binomial transform of this sequence.
 * @author Gregory Morse
 */
public class A101910 extends CachedSequence {

  /** Construct the sequence. */
  public A101910() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final long n = index.longValueExact();
    return n == 0 ? Z.ONE : BinomialTransformTerms.parity(n - 1, Parity.SUM, k -> a(Long.bitCount(k)));
  }
}
