package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295203 Number of nX6 0..1 arrays with each 1 horizontally or vertically adjacent to 2 or 4 1s.
 * @author Gregory Morse
 */
public class A295203 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295203() {
    super(6, Directions.VERTICAL, 2, 4);
  }
}
