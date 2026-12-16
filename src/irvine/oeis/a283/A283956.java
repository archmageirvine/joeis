package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283956 Number of 7Xn 0..1 arrays with no 1 equal to more than three of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A283956 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283956() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 1, 0, 1, 2, 3);
  }
}
