package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283640
 * @author Gregory Morse
 */
public class A283640 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283640() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1);
  }
}
