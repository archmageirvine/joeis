package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282968 Number of nX7 0..1 arrays with no 1 equal to more than one of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A282968 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282968() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1);
  }
}
