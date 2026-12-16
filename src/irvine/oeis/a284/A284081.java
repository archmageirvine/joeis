package irvine.oeis.a284;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A284081 Number of 7Xn 0..1 arrays with no 1 equal to more than three of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A284081 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A284081() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2, 3);
  }
}
