package irvine.oeis.a163;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163339
 * @author Gregory Morse
 */
public class A163339 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163339() {
    super(1, new A163335(), v -> v.add(1));
  }
}
