package irvine.oeis.a258;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A258334 A258217(n) / 7.
 * @author Gregory Morse
 */
public class A258334 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A258334() {
    super(1, new A258217(), v -> v.divide(7));
  }
}
