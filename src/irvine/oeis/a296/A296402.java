package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296402 Number of nX5 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 2 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A296402 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296402() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 2, 3);
  }
}
