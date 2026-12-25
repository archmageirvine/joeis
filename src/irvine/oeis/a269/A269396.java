package irvine.oeis.a269;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A269396 Permutation of natural numbers: a(n) = A269394(A269172(n)) = A269172(3*A269172(n)) / 3.
 * @author Gregory Morse
 */
public class A269396 extends DirectTransformSequence {
  /** Construct the sequence. */
  public A269396() {
    super(1, DirectSequence.create(new A269394()), new A269172());
  }
}
