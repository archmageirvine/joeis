package irvine.oeis.a281;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A281164 Number of nX7 0..1 arrays with no element equal to more than three of its king-move neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281164 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A281164() {
    super(7, Directions.KING, true, false, 2, 0, 1, 2, 3);
  }
}
