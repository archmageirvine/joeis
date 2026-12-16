package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283521 Number of nX7 0..1 arrays with no 1 equal to more than three of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283521 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283521() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2, 3);
  }
}
