package irvine.oeis.a258;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A258329 A258188(n) / 7.
 * @author Gregory Morse
 */
public class A258329 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A258329() {
    super(1, new A258188(), v -> v.divide(7));
  }
}
