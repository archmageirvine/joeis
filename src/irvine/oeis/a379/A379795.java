package irvine.oeis.a379;

import irvine.oeis.SquareDistanceRunSequence;

/**
 * A379795 Length of n-th block of consecutive positive terms in A377091.
 * @author Gregory Morse
 */
public class A379795 extends SquareDistanceRunSequence {

  /** Construct the sequence. */
  public A379795() {
    super(Measure.POSITIVE_LENGTH);
  }
}
