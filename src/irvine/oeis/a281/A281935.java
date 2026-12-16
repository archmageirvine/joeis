package irvine.oeis.a281;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A281935 Number of nX7 0..1 arrays with no element equal to more than four of its king-move neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281935 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A281935() {
    super(7, Directions.KING, true, false, 2, 0, 1, 2, 3, 4);
  }
}
