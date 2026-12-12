package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295982 Number of nX5 0..1 arrays with each 1 adjacent to 2 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A295982 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295982() {
    super(5, Directions.KING, 2, 3);
  }
}
