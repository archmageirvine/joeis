package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283578 Number of 7Xn 0..1 arrays with no 1 equal to more than one of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A283578 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283578() {
    super(7, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 1, 0, 1);
  }
}
