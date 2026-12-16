package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296576 Number of nX6 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 0, 1 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A296576 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296576() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 0, 1, 3);
  }
}
