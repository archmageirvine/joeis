package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295273 Number of nX6 0..1 arrays with each 1 horizontally or vertically adjacent to 0, 1 or 4 1s.
 * @author Gregory Morse
 */
public class A295273 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295273() {
    super(6, Directions.VERTICAL, 0, 1, 4);
  }
}
