package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282967 Number of nX6 0..1 arrays with no 1 equal to more than one of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A282967 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282967() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1);
  }
}
