package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283730 Number of 5Xn 0..1 arrays with no 1 equal to more than two of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A283730 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283730() {
    super(5, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 1, 0, 1, 2);
  }
}
