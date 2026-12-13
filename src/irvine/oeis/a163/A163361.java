package irvine.oeis.a163;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163361
 * @author Gregory Morse
 */
public class A163361 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163361() {
    super(1, new A163357(), v -> v.add(1));
  }
}
