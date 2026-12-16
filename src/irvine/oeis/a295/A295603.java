package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295603 Number of n X 5 0..1 arrays with each 1 horizontally or vertically adjacent to 0, 2, 3 or 4 1s.
 * @author Gregory Morse
 */
public class A295603 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295603() {
    super(5, Directions.VERTICAL, 0, 2, 3, 4);
  }
}
