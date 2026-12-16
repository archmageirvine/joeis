package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296318 Number of nX6 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 1 neighboring 1.
 * @author Gregory Morse
 */
public class A296318 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296318() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 1);
  }
}
