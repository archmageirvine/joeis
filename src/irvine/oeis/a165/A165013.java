package irvine.oeis.a165;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A165013 a(n) = A165012(n)/3.
 * @author Gregory Morse
 */
public class A165013 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A165013() {
    super(0, new A165012(), v -> v.divide(3));
  }
}
