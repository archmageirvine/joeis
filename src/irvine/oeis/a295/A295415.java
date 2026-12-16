package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295415 Number of n X 7 0..1 arrays with each 1 horizontally or vertically adjacent to 1, 2 or 3 1's.
 * @author Gregory Morse
 */
public class A295415 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295415() {
    super(7, Directions.VERTICAL, 1, 2, 3);
  }
}
