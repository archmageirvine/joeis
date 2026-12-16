package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296395 Number of nX7 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 1 or 3 neighboring 1s.
 * @author Gregory Morse
 */
public class A296395 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296395() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 1, 3);
  }
}
