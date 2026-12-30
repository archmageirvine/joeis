package irvine.oeis.a269;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A269395 Permutation of natural numbers: a(n) = A269171(A269393(n)) = A269171(A269171(3*n)/3).
 * @author Gregory Morse
 */
public class A269395 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A269395() {
    super(1, DirectSequence.create(new A269171()), new A269393());
  }
}
