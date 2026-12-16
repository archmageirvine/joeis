package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296539 Number of n X 6 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 2 or 4 neighboring 1's.
 * @author Gregory Morse
 */
public class A296539 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296539() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 2, 4);
  }
}
