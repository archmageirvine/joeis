package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296540 Number of nX7 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 2 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A296540 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296540() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 2, 4);
  }
}
