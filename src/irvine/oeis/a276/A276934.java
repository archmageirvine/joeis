package irvine.oeis.a276;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A276934
 * @author Gregory Morse
 */
public class A276934 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A276934() {
    super(0, new A276933(), n -> n.divide(6));
  }
}
