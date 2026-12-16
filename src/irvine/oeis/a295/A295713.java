package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295713 Number of nX5 0..1 arrays with each 1 horizontally or vertically adjacent to 0, 1, 2 or 4 1s.
 * @author Gregory Morse
 */
public class A295713 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295713() {
    super(5, Directions.VERTICAL, 0, 1, 2, 4);
  }
}
