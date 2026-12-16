package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295212 Number of nX7 0..1 arrays with each 1 horizontally or vertically adjacent to 2 or 3 1s.
 * @author Gregory Morse
 */
public class A295212 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295212() {
    super(7, Directions.VERTICAL, 2, 3);
  }
}
