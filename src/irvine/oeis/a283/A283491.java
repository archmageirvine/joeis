package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283491 Number of nX5 0..1 arrays with no 1 equal to more than three of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A283491 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283491() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2, 3);
  }
}
