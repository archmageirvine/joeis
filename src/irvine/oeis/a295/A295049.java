package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295049 Number of nX6 0..1 arrays with each 1 horizontally or vertically adjacent to 0 or 2 1s.
 * @author Gregory Morse
 */
public class A295049 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295049() {
    super(6, Directions.VERTICAL, 0, 2);
  }
}
