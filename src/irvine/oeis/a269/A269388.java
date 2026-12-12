package irvine.oeis.a269;

import irvine.oeis.DirectSequence;
import irvine.oeis.a260.A260742;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A269388 Permutation of natural numbers: a(1) = 0, after which, a(2n) = 1 + 2*a(n), a(2n+1) = 2 * a(A269380(n)).
 * @author Gregory Morse
 */
public class A269388 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A269388() {
    super(1, DirectSequence.create(new A269378()), new A260742());
  }
}
