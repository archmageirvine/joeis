package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296384 Number of nX6 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 1 or 2 neighboring 1s.
 * @author Gregory Morse
 */
public class A296384 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296384() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 1, 2);
  }
}
