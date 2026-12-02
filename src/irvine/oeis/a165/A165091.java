package irvine.oeis.a165;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A165091 a(n) = A165090(n)/7.
 * @author Gregory Morse
 */
public class A165091 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A165091() {
    super(0, new A165090(), v -> v.divide(7));
  }
}
