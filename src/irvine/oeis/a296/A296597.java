package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296597 Number of n X 6 0..1 arrays with each 1 horizontally, vertically or antidiagonally adjacent to 1, 2 or 3 neighboring 1's.
 * @author Gregory Morse
 */
public class A296597 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296597() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, 1, 2, 3);
  }
}
