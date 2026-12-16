package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283099 Number of nX7 0..1 arrays with no 1 equal to more than one of its horizontal and vertical neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283099 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283099() {
    super(7, Directions.VERTICAL, true, true, 2, 0, 1);
  }
}
