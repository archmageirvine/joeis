package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296333 Number of nX6 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 0 or 2 neighboring 1s.
 * @author Gregory Morse
 */
public class A296333 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296333() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 0, 2);
  }
}
