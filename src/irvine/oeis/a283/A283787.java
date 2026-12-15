package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283787
 * @author Gregory Morse
 */
public class A283787 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283787() {
    super(4, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2);
  }
}
