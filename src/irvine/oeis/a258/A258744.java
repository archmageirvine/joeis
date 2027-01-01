package irvine.oeis.a258;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A258744 Fixed points in A258742.
 * @author Gregory Morse
 */
public class A258744 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A258744() {
    super(1, new A258742());
  }
}
