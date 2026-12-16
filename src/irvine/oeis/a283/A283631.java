package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283631 Number of nX5 0..1 arrays with no 1 equal to more than one of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283631 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283631() {
    super(5, Directions.DIAGONAL_ANTIDIAGONAL, true, true, 2, 0, 1);
  }
}
