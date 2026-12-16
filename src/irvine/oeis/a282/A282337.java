package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282337 Number of nX7 0..1 arrays with no 1 equal to more than four of its king-move neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A282337 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282337() {
    super(7, Directions.KING, true, true, 1, 0, 1, 2, 3, 4);
  }
}
