package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283229 Number of n X 5 0..1 arrays with no 1 equal to more than two of its horizontal and vertical neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283229 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283229() {
    super(5, Directions.VERTICAL, true, true, 2, 0, 1, 2);
  }
}
