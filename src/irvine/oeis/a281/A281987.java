package irvine.oeis.a281;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A281987 Number of nX7 0..1 arrays with no element unequal to more than four of its king-move neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281987 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A281987() {
    super(7, Directions.KING, false, false, 1, 0, 1, 2, 3, 4);
  }
}
