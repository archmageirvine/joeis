package irvine.oeis.a284;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A284808 Fixed points of the transform A284807.
 * @author Gregory Morse
 */
public class A284808 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A284808() {
    super(1, new A284807(), 0);
  }
}
