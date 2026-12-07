package irvine.oeis.a165;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A165111 a(n) = A165110(n)/8.
 * @author Gregory Morse
 */
public class A165111 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A165111() {
    super(0, new A165110(), v -> v.divide(8));
  }
}
