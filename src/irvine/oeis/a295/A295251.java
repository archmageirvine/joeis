package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295251 Number of n X 6 0..1 arrays with each 1 horizontally or vertically adjacent to 0, 1 or 3 1's.
 * @author Gregory Morse
 */
public class A295251 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295251() {
    super(6, Directions.VERTICAL, 0, 1, 3);
  }
}
