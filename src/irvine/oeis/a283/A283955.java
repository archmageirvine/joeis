package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283955
 * @author Gregory Morse
 */
public class A283955 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283955() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 1, 0, 1, 2, 3);
  }
}
