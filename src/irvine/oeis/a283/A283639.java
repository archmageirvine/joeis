package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283639
 * @author Gregory Morse
 */
public class A283639 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283639() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1);
  }
}
