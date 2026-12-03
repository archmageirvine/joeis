package irvine.oeis.a080;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A080298 Positions of A080299 in A014486.
 * @author Gregory Morse
 */
public class A080298 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A080298() {
    super(0, DirectSequence.create(new A080300()), new A080299());
  }
}
