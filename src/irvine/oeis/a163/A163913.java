package irvine.oeis.a163;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163913
 * @author Gregory Morse
 */
public class A163913 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163913() {
    super(new A163914(), v -> v.multiply(3));
  }
}
