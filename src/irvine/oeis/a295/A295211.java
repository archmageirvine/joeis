package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295211 Number of nX6 0..1 arrays with each 1 horizontally or vertically adjacent to 2 or 3 1s.
 * @author Gregory Morse
 */
public class A295211 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295211() {
    super(6, Directions.VERTICAL, 2, 3);
  }
}
