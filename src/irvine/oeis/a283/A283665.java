package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283665 Number of nX7 0..1 arrays with no element unequal to more than four of its king-move neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A283665 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283665() {
    super(7, Directions.KING, false, false, 2, 0, 1, 2, 3, 4);
  }
}
