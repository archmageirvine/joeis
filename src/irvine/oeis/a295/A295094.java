package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295094 Number of nX5 0..1 arrays with each 1 horizontally or vertically adjacent to 1 or 3 1s.
 * @author Gregory Morse
 */
public class A295094 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295094() {
    super(5, Directions.VERTICAL, 1, 3);
  }
}
