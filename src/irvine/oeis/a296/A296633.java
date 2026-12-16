package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296633 Number of nX6 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 0, 2 or 4 neighboring 1s.
 * @author Gregory Morse
 */
public class A296633 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296633() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 0, 2, 4);
  }
}
