package irvine.oeis.a284;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A284081
 * @author Gregory Morse
 */
public class A284081 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A284081() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2, 3);
  }
}
