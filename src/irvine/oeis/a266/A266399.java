package irvine.oeis.a266;

import irvine.oeis.DirectSequence;
import irvine.oeis.a088.A088359;
import irvine.oeis.a188.A188163;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A266399 a(n) = A188163(A088359(n)); positions where A004001 obtains unique values.
 * @author Gregory Morse
 */
public class A266399 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A266399() {
    super(1, DirectSequence.create(new A188163()), new A088359());
  }
}
