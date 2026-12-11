package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295845 Number of n X 6 0..1 arrays with each 1 adjacent to 1 or 2 king-move neighboring 1's.
 * @author Gregory Morse
 */
public class A295845 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295845() {
    super(6, Directions.KING, 1, 2);
  }
}
