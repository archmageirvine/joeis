package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283346 Number of nX7 0..1 arrays with no 1 equal to more than two of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A283346 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283346() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2);
  }
}
