package irvine.oeis.a266;

import irvine.oeis.DirectSequence;
import irvine.oeis.a265.A265894;
import irvine.oeis.a265.A265899;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266120 Local maxima of A265894 just before its descents: a(n) = A265894(A265899(n) - 1).
 * @author Gregory Morse
 */
public class A266120 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A266120() {
    super(1, DirectSequence.create(new A265894()), new SimpleTransformSequence(1, new A265899(), n -> n.subtract(1)));
  }
}
