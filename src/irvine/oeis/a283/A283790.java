package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283790
 * @author Gregory Morse
 */
public class A283790 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283790() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2);
  }
}
