package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282591 Number of nX6 0..1 arrays with no 1 equal to more than two of its king-move neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A282591 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282591() {
    super(6, Directions.KING, true, true, 2, 0, 1, 2);
  }
}
