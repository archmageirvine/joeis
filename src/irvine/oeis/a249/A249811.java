package irvine.oeis.a249;

import irvine.oeis.DirectSequence;
import irvine.oeis.a246.A246676;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A249811 Permutation of natural numbers: a(n) = A249741(A001511(n), A003602(n)).
 * @author Gregory Morse
 */
public class A249811 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A249811() {
    super(1, DirectSequence.create(new A249815()), new A246676());
  }
}
