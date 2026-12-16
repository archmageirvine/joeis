package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296553 Number of nX7 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 3 or 6 neighboring 1s.
 * @author Gregory Morse
 */
public class A296553 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296553() {
    super(7, Directions.VERTICAL_ANTIDIAGONAL, 3, 6);
  }
}
