package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295941 Number of nX6 0..1 arrays with each 1 adjacent to 1 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A295941 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295941() {
    super(6, Directions.KING, 1, 3);
  }
}
