package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295119 Number of nX7 0..1 arrays with each 1 horizontally or vertically adjacent to 1 or 4 1s.
 * @author Gregory Morse
 */
public class A295119 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295119() {
    super(7, Directions.VERTICAL, 1, 4);
  }
}
