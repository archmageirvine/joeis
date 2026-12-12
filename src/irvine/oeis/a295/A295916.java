package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295916 Number of nX6 0..1 arrays with each 1 adjacent to 0 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A295916 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295916() {
    super(6, Directions.KING, 0, 3);
  }
}
