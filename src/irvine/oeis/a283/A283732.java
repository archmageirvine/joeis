package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283732
 * @author Gregory Morse
 */
public class A283732 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283732() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 1, 0, 1, 2);
  }
}
