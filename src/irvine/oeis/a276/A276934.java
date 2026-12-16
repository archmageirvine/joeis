package irvine.oeis.a276;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A276934 Row 3 of A276616: a(n) = A276933(n) / 6.
 * @author Gregory Morse
 */
public class A276934 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A276934() {
    super(0, new A276933(), n -> n.divide(6));
  }
}
