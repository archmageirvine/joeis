package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295204 Number of nX7 0..1 arrays with each 1 horizontally or vertically adjacent to 2 or 4 1s.
 * @author Gregory Morse
 */
public class A295204 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295204() {
    super(7, Directions.VERTICAL, 2, 4);
  }
}
