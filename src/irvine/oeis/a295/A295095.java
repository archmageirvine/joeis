package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295095 Number of nX6 0..1 arrays with each 1 horizontally or vertically adjacent to 1 or 3 1s.
 * @author Gregory Morse
 */
public class A295095 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295095() {
    super(6, Directions.VERTICAL, 1, 3);
  }
}
