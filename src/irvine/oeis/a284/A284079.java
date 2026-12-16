package irvine.oeis.a284;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A284079 Number of 5 X n 0..1 arrays with no 1 equal to more than three of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A284079 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A284079() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2, 3);
  }
}
