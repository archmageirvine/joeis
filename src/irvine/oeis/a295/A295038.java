package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295038 Number of nX6 0..1 arrays with each 1 horizontally or vertically adjacent to 1 or 2 1s.
 * @author Gregory Morse
 */
public class A295038 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295038() {
    super(6, Directions.VERTICAL, 1, 2);
  }
}
