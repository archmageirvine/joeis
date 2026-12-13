package irvine.oeis.a163;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163363 Hilbert curve in N X N grid, one-based, starting downwards from the top-left corner.
 * @author Gregory Morse
 */
public class A163363 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163363() {
    super(1, new A163359(), v -> v.add(1));
  }
}
