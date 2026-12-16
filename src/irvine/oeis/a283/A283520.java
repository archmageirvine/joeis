package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283520 Number of nX6 0..1 arrays with no 1 equal to more than three of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283520 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283520() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2, 3);
  }
}
