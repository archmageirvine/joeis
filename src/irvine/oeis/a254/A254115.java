package irvine.oeis.a254;

import irvine.oeis.DirectSequence;
import irvine.oeis.a048.A048673;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A254115 Permutation of natural numbers: a(n) = A254104(A048673(n)).
 * @author Gregory Morse
 */
public class A254115 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A254115() {
    super(1, DirectSequence.create(new A254104()), new A048673());
  }
}
