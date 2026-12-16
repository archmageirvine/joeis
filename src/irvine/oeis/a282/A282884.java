package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282884 Number of nX7 0..1 arrays with no 1 equal to more than one of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A282884 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282884() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, true, true, 1, 0, 1);
  }
}
