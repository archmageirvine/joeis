package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283638
 * @author Gregory Morse
 */
public class A283638 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283638() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1);
  }
}
