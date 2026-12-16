package irvine.oeis.a284;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A284072 Number of n X 5 0..1 arrays with no 1 equal to more than three of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A284072 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A284072() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2, 3);
  }
}
