package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295983 Number of n X 6 0..1 arrays with each 1 adjacent to 2 or 3 king-move neighboring 1's.
 * @author Gregory Morse
 */
public class A295983 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295983() {
    super(6, Directions.KING, 2, 3);
  }
}
