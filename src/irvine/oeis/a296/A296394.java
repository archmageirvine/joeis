package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296394 Number of nX6 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 1 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A296394 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296394() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 1, 3);
  }
}
