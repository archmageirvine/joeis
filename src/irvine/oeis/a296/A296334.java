package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296334 Number of nX7 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 0 or 2 neighboring 1s.
 * @author Gregory Morse
 */
public class A296334 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296334() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 0, 2);
  }
}
