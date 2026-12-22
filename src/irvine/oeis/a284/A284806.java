package irvine.oeis.a284;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A284806 Fixed points of the transform A284805.
 * @author Gregory Morse
 */
public class A284806 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A284806() {
    super(1, new A284805(), 0);
  }
}
