package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295378 Number of nX7 0..1 arrays with each 1 horizontally or vertically adjacent to 0, 2 or 4 1s.
 * @author Gregory Morse
 */
public class A295378 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295378() {
    super(7, Directions.VERTICAL, 0, 2, 4);
  }
}
