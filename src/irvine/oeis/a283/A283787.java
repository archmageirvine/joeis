package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283787 Number of 4Xn 0..1 arrays with no 1 equal to more than two of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283787 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283787() {
    super(4, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2);
  }
}
