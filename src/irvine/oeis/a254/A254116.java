package irvine.oeis.a254;

import irvine.oeis.a064.A064989;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A254116 Permutation of natural numbers: a(n) = A064216(A254103(n)).
 * @author Gregory Morse
 */
public class A254116 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A254116() {
    super(1, new A064989(), new SimpleTransformSequence(1, new A254103().skip(), v -> v.multiply2().subtract(1)));
  }
}
