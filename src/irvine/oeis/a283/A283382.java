package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283382 Number of nX4 0..1 arrays with no 1 equal to more than two of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283382 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283382() {
    super(4, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2);
  }
}
