package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296383 Number of nX5 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 1 or 2 neighboring 1s.
 * @author Gregory Morse
 */
public class A296383 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296383() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, 1, 2);
  }
}
