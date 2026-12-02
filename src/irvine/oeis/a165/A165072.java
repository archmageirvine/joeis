package irvine.oeis.a165;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A165072 a(n) = A165071(n)/6.
 * @author Gregory Morse
 */
public class A165072 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A165072() {
    super(0, new A165071(), v -> v.divide(6));
  }
}
