package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282590 Number of n X 5 0..1 arrays with no 1 equal to more than two of its king-move neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A282590 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282590() {
    super(5, Directions.KING, true, true, 2, 0, 1, 2);
  }
}
