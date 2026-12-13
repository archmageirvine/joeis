package irvine.oeis.a163;

import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163915 Permutation A163355 applied thrice.
 * @author Gregory Morse
 */
public class A163915 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163915() {
    super(0, new A163355(), new A163905());
  }
}
