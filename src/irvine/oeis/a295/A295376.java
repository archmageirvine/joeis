package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295376 Number of nX5 0..1 arrays with each 1 horizontally or vertically adjacent to 0, 2 or 4 1s.
 * @author Gregory Morse
 */
public class A295376 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295376() {
    super(5, Directions.VERTICAL, 0, 2, 4);
  }
}
