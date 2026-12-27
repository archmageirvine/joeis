package irvine.oeis.a114;

import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A114734 One of a family of six fractal sequences that transform into each other.
 * @author Gregory Morse
 */
public class A114734 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A114734() {
    super(1, new A114731());
  }
}
