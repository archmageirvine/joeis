package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296325 Number of nX6 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 2 neighboring 1s.
 * @author Gregory Morse
 */
public class A296325 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296325() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 2);
  }
}
