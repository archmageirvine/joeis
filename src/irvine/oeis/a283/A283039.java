package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283039 Number of n X 5 0..1 arrays with no 1 equal to more than one of its horizontal and vertical neighbors, with the exception of exactly one element.
 * @author Gregory Morse
 */
public class A283039 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283039() {
    super(5, Directions.VERTICAL, true, true, 1, 0, 1);
  }
}
