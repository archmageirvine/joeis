package irvine.oeis.a284;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A284078 Number of 4Xn 0..1 arrays with no 1 equal to more than three of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A284078 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A284078() {
    super(4, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2, 3);
  }
}
