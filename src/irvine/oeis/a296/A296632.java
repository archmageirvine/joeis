package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296632 Number of nX5 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 0, 2 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A296632 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296632() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 0, 2, 4);
  }
}
