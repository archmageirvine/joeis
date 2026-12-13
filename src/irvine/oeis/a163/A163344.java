package irvine.oeis.a163;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163344
 * @author Gregory Morse
 */
public class A163344 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163344() {
    super(new A163343(), v -> v.divide(4));
  }
}
