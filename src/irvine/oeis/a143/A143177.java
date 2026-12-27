package irvine.oeis.a143;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A143177 a(n) = A143176(n)/n.
 * @author Gregory Morse
 */
public class A143177 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A143177() {
    super(1, new A143176(), (n, k) -> k.divide(n));
  }
}
