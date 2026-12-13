package irvine.oeis.a163;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163916 Permutation A163356 applied thrice.
 * @author Gregory Morse
 */
public class A163916 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163916() {
    super(0, DirectSequence.create(new A163356()), new A163906());
  }
}
