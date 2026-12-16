package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295529 Number of nX6 0..1 arrays with each 1 horizontally or vertically adjacent to 1, 2 or 4 1s.
 * @author Gregory Morse
 */
public class A295529 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295529() {
    super(6, Directions.VERTICAL, 1, 2, 4);
  }
}
