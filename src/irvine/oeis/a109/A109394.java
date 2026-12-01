package irvine.oeis.a109;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000934;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A109394 A000934(A000934(n)).
 * @author Gregory Morse
 */
public class A109394 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A109394() {
    super(0, DirectSequence.create(new A000934()), new A000934());
  }
}
