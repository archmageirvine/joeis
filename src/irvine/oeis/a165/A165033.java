package irvine.oeis.a165;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A165033 a(n) = A165032(n)/4.
 * @author Gregory Morse
 */
public class A165033 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A165033() {
    super(0, new A165032(), v -> v.divide(4));
  }
}
