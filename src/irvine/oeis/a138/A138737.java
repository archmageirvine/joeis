package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A138737 The n-th term of the n-th inverse binomial transform of this sequence equals (n+1)^(n-1) for n&gt;=0.
 * @author Gregory Morse
 */
public class A138737 extends MemorySequence {

  /** Construct the sequence. */
  public A138737() {
    super();
  }

  @Override
  protected Z computeNext() {
    final int n = size();
    return n == 0 ? Z.ONE : Z.valueOf(n + 1L).pow(n - 1).subtract(BinomialTransformTerms.weighted(n, -n, k -> k == n ? Z.ZERO : a(k)));
  }
}
