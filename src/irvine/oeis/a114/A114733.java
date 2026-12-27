package irvine.oeis.a114;

import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A114733 One of a family of six fractal sequences that transforms into each other.
 * @author Gregory Morse
 */
public class A114733 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A114733() {
    super(1, new A114730());
  }
}
