package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295917 Number of n X 7 0..1 arrays with each 1 adjacent to 0 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A295917 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295917() {
    super(7, Directions.KING, 0, 3);
  }
}
