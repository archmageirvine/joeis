package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282882 Number of nX5 0..1 arrays with no 1 equal to more than one of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A282882 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282882() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, true, 1, 0, 1);
  }
}
