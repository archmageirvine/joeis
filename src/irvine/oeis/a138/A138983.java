package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A138983 a(n) = (n+1)-th term of the (n+1)-th inverse binomial transform of this sequence for n&gt;=0.
 * @author Gregory Morse
 */
public class A138983 extends MemorySequence {

  /** Construct the sequence. */
  public A138983() {
    super();
  }

  @Override
  protected Z computeNext() {
    final int n = size();
    return n == 0 ? Z.ONE : a(n - 1).subtract(BinomialTransformTerms.weighted(n, -n, k -> k == n ? Z.ZERO : a(k)));
  }
}
