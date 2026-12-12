package irvine.oeis.a163;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163906
 * @author Gregory Morse
 */
public class A163906 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163906() {
    super(0, DirectSequence.create(new A163356()), new A163356());
  }
}
