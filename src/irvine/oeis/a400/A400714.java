package irvine.oeis.a400;

import irvine.oeis.SquareDistanceRunSequence;

/**
 * A400714 Indices of crossings in A377091 (see A400713 for further information).
 * @author Gregory Morse
 */
public class A400714 extends SquareDistanceRunSequence {

  /** Construct the sequence. */
  public A400714() {
    super(Measure.CROSS_INDEX);
  }
}
