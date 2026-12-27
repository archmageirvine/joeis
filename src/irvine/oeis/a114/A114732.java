package irvine.oeis.a114;

import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A114732 One of a family of six fractal sequences that transform into each other.
 * @author Gregory Morse
 */
public class A114732 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A114732() {
    super(1, new A114729());
  }
}
