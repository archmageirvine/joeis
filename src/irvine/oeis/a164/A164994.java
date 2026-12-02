package irvine.oeis.a164;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A164994 a(n) = A164993(n)/2.
 * @author Gregory Morse
 */
public class A164994 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A164994() {
    super(0, new A164993(), v -> v.divide(2));
  }
}
