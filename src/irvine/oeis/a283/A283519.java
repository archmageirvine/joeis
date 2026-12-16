package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283519 Number of nX5 0..1 arrays with no 1 equal to more than three of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283519 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283519() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2, 3);
  }
}
