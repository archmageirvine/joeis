package irvine.oeis.a269;

import irvine.oeis.DirectSequence;
import irvine.oeis.a260.A260742;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A269386 Permutation of nonnegative integers: a(1) = 0, a(2) = 1, a(2n) = 2*a(n), a(2n+1) = 1 + 2*a(A269380(2n+1)).
 * @author Gregory Morse
 */
public class A269386 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A269386() {
    super(1, DirectSequence.create(new A269376()), new A260742());
  }
}
