package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282336 Number of nX6 0..1 arrays with no 1 equal to more than four of its king-move neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A282336 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282336() {
    super(6, Directions.KING, true, true, 1, 0, 1, 2, 3, 4);
  }
}
