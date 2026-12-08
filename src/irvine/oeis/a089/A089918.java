package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A089918 (n+1)*a(n) equals the (n+1)-th term of the n-th binomial transform of this sequence.
 * @author Gregory Morse
 */
public class A089918 extends MemorySequence {

  /** Construct the sequence. */
  public A089918() {
    super();
  }

  @Override
  protected Z computeNext() {
    final int n = size();
    return n == 0 ? Z.ONE : BinomialTransformTerms.weighted(n, n, k -> k == n ? Z.ZERO : a(k)).divide(n);
  }
}
