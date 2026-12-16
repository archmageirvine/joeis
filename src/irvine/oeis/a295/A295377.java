package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295377 Number of nX6 0..1 arrays with each 1 horizontally or vertically adjacent to 0, 2 or 4 1s.
 * @author Gregory Morse
 */
public class A295377 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295377() {
    super(6, Directions.VERTICAL, 0, 2, 4);
  }
}
