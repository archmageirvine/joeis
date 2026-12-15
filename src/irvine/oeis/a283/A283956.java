package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283956
 * @author Gregory Morse
 */
public class A283956 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283956() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 1, 0, 1, 2, 3);
  }
}
