package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295210 Number of nX5 0..1 arrays with each 1 horizontally or vertically adjacent to 2 or 3 1s.
 * @author Gregory Morse
 */
public class A295210 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295210() {
    super(5, Directions.VERTICAL, 2, 3);
  }
}
