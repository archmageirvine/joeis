package irvine.oeis.a163;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163362
 * @author Gregory Morse
 */
public class A163362 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163362() {
    super(1, new A163358(), v -> v.add(1));
  }
}
