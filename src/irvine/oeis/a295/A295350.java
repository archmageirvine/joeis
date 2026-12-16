package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295350 Number of n X 6 0..1 arrays with each 1 horizontally or vertically adjacent to 0, 2 or 3 1's.
 * @author Gregory Morse
 */
public class A295350 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295350() {
    super(6, Directions.VERTICAL, 0, 2, 3);
  }
}
