package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283788
 * @author Gregory Morse
 */
public class A283788 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283788() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2);
  }
}
