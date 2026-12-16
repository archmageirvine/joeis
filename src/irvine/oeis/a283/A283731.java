package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283731 Number of 6Xn 0..1 arrays with no 1 equal to more than two of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A283731 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283731() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 1, 0, 1, 2);
  }
}
