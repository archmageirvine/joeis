package irvine.oeis.a165;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A165052 a(n) = A165051(n)/5.
 * @author Gregory Morse
 */
public class A165052 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A165052() {
    super(0, new A165051(), v -> v.divide(5));
  }
}
