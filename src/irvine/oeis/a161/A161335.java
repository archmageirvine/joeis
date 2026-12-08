package irvine.oeis.a161;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161335 a(n) = A161330(n)*2.
 * @author Gregory Morse
 */
public class A161335 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161335() {
    super(0, new A161330(), v -> v.multiply2());
  }
}
