package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282966 Number of nX5 0..1 arrays with no 1 equal to more than one of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A282966 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282966() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1);
  }
}
