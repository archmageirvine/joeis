package irvine.oeis.a284;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A284802 Fixed points of the transform A284801.
 * @author Gregory Morse
 */
public class A284802 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A284802() {
    super(1, new A284801(), 0);
  }
}
