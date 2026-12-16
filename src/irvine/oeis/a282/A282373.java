package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282373 Number of nX4 0..1 arrays with no 1 equal to more than four of its king-move neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A282373 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282373() {
    super(4, Directions.KING, true, true, 2, 0, 1, 2, 3, 4);
  }
}
