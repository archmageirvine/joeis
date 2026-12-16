package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282790 Number of nX7 0..1 arrays with no 1 equal to more than one of its king-move neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A282790 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282790() {
    super(7, Directions.KING, true, true, 1, 0, 1);
  }
}
