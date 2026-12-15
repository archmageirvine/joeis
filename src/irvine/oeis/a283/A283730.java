package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283730
 * @author Gregory Morse
 */
public class A283730 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283730() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 1, 0, 1, 2);
  }
}
