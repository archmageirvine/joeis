package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296585 Number of n X 5 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 0, 2 or 3 neighboring 1's.
 * @author Gregory Morse
 */
public class A296585 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296585() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 0, 2, 3);
  }
}
