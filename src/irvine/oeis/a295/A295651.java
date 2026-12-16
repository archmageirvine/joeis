package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295651 Number of nX7 0..1 arrays with each 1 horizontally or vertically adjacent to 0, 1, 3 or 4 1s.
 * @author Gregory Morse
 */
public class A295651 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295651() {
    super(7, Directions.VERTICAL, 0, 1, 3, 4);
  }
}
