package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283781 Number of n X 5 0..1 arrays with no 1 equal to more than two of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283781 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283781() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2);
  }
}
