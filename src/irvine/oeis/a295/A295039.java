package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295039 Number of nX7 0..1 arrays with each 1 horizontally or vertically adjacent to 1 or 2 1s.
 * @author Gregory Morse
 */
public class A295039 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295039() {
    super(7, Directions.VERTICAL, 1, 2);
  }
}
