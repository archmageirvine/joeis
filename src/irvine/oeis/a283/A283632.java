package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283632 Number of nX6 0..1 arrays with no 1 equal to more than one of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283632 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283632() {
    super(6, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 2, 0, 1);
  }
}
