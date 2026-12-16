package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283789 Number of 6Xn 0..1 arrays with no 1 equal to more than two of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283789 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283789() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2);
  }
}
