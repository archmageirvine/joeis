package irvine.oeis.a163;

import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163334
 * @author Gregory Morse
 */
public class A163334 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163334() {
    super(0, new A163332(), new A163328());
  }
}
