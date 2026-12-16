package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283231 Number of nX7 0..1 arrays with no 1 equal to more than two of its horizontal and vertical neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283231 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283231() {
    super(7, Directions.VERTICAL, true, true, 2, 0, 1, 2);
  }
}
