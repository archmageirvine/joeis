package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282478 Number of nX5 0..1 arrays with no 1 equal to more than three of its king-move neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A282478 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282478() {
    super(5, Directions.KING, true, true, 2, 0, 1, 2, 3);
  }
}
