package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282376 Number of nX7 0..1 arrays with no 1 equal to more than four of its king-move neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A282376 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282376() {
    super(7, Directions.KING, true, true, 2, 0, 1, 2, 3, 4);
  }
}
