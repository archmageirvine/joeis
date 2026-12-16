package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295549 Number of n X 6 0..1 arrays with each 1 horizontally or vertically adjacent to 1, 3 or 4 1's.
 * @author Gregory Morse
 */
public class A295549 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295549() {
    super(6, Directions.VERTICAL, 1, 3, 4);
  }
}
