package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.transform.BinomialTransformTerms.Parity;

/**
 * A101910 A fractal sequence such that a(n) = A101911(A000120(n-1)) for n&gt;0, where A101911 is the binomial transform of this sequence.
 * transform of this sequence.
 * @author Gregory Morse
 */
public class A101910 extends MemorySequence {

  /** Construct the sequence. */
  public A101910() {
    super();
  }

  @Override
  protected Z computeNext() {
    final long n = size();
    return n == 0 ? Z.ONE : BinomialTransformTerms.parity(n - 1, Parity.SUM, k -> a(Long.bitCount(k)));
  }
}
