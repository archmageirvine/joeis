package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295942 Number of nX7 0..1 arrays with each 1 adjacent to 1 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A295942 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295942() {
    super(7, Directions.KING, 1, 3);
  }
}
