package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283640 Number of 7Xn 0..1 arrays with no 1 equal to more than one of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283640 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283640() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1);
  }
}
