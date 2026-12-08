package irvine.oeis.a379;

import irvine.oeis.SquareDistanceRunSequence;

/**
 * A379796 Length of n-th block of consecutive negative terms in A377091.
 * @author Gregory Morse
 */
public class A379796 extends SquareDistanceRunSequence {

  /** Construct the sequence. */
  public A379796() {
    super(Measure.NEGATIVE_LENGTH);
  }
}
