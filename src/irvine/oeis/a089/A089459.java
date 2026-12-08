package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.HyperbinomialTransformTerms;

/**
 * A089459 Shifts 2 places left under the hyperbinomial transform.
 * @author Gregory Morse
 */
public class A089459 extends MemorySequence {

  /** Construct the sequence. */
  public A089459() {
    super();
  }

  @Override
  protected Z computeNext() {
    final long n = size();
    return n < 2 ? Z.ONE : HyperbinomialTransformTerms.term(n - 2, 1, this::a);
  }
}
