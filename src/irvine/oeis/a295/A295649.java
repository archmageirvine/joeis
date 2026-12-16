package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295649 Number of n X 5 0..1 arrays with each 1 horizontally or vertically adjacent to 0, 1, 3 or 4 1's.
 * @author Gregory Morse
 */
public class A295649 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295649() {
    super(5, Directions.VERTICAL, 0, 1, 3, 4);
  }
}
