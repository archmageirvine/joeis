package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295550 Number of nX7 0..1 arrays with each 1 horizontally or vertically adjacent to 1, 3 or 4 1s.
 * @author Gregory Morse
 */
public class A295550 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295550() {
    super(7, Directions.VERTICAL, 1, 3, 4);
  }
}
