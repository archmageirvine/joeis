package irvine.oeis.a161;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161333 a(n) = A161330(n)*3.
 * @author Gregory Morse
 */
public class A161333 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161333() {
    super(0, new A161330(), v -> v.multiply(3));
  }
}
