package irvine.oeis.a276;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A276931 Row 2 of A276616: a(n) = A276932(n)/2.
 * @author Gregory Morse
 */
public class A276931 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A276931() {
    super(0, new A276932(), n -> n.divide(2));
  }
}
