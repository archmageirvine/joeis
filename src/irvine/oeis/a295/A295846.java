package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295846 Number of nX7 0..1 arrays with each 1 adjacent to 1 or 2 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A295846 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295846() {
    super(7, Directions.KING, 1, 2);
  }
}
