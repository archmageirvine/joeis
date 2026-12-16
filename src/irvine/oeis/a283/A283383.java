package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283383 Number of nX5 0..1 arrays with no 1 equal to more than two of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283383 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283383() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2);
  }
}
