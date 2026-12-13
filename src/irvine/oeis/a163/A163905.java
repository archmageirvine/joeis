package irvine.oeis.a163;

import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163905 Permutation A163355 applied twice.
 * @author Gregory Morse
 */
public class A163905 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163905() {
    super(0, new A163355(), new A163355());
  }
}
