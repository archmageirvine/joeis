package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283723 Number of n X 5 0..1 arrays with no 1 equal to more than two of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A283723 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283723() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2);
  }
}
