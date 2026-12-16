package irvine.oeis.a284;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A284080 Number of 6Xn 0..1 arrays with no 1 equal to more than three of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A284080 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A284080() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2, 3);
  }
}
