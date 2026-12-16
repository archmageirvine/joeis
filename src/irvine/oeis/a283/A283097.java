package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283097 Number of nX5 0..1 arrays with no 1 equal to more than one of its horizontal and vertical neighbors, with the exception of exactly two elements.
 * @author Gregory Morse
 */
public class A283097 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283097() {
    super(5, Directions.VERTICAL, true, true, 2, 0, 1);
  }
}
