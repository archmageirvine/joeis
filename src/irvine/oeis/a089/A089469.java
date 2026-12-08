package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A089469 a(n+1) = the n-th term of the n-th binomial transform.
 * @author Gregory Morse
 */
public class A089469 extends MemorySequence {

  /** Construct the sequence. */
  public A089469() {
    super();
  }

  @Override
  protected Z computeNext() {
    final long n = size() - 1L;
    return n < 0 ? Z.ONE : BinomialTransformTerms.weighted(n, n, this::a);
  }
}
