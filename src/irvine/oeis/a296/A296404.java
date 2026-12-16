package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296404 Number of n X 7 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 2 or 3 neighboring 1's.
 * @author Gregory Morse
 */
public class A296404 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296404() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 2, 3);
  }
}
