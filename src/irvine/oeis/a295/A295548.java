package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295548 Number of nX5 0..1 arrays with each 1 horizontally or vertically adjacent to 1, 3 or 4 1s.
 * @author Gregory Morse
 */
public class A295548 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295548() {
    super(5, Directions.VERTICAL, 1, 3, 4);
  }
}
