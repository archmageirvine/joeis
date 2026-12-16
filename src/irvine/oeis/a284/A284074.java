package irvine.oeis.a284;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A284074 Number of nX7 0..1 arrays with no 1 equal to more than three of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A284074 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A284074() {
    super(7, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2, 3);
  }
}
