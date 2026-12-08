package irvine.oeis.a151;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A151733 A151731/2.
 * @author Gregory Morse
 */
public class A151733 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A151733() {
    super(0, new A151731(), v -> v.divide(2));
  }
}
