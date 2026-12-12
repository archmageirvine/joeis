package irvine.oeis.a295;

import irvine.oeis.KingNeighborArray;

/**
 * A295780 Number of nX7 0..1 arrays with each 1 adjacent to 0 or 2 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A295780 extends KingNeighborArray {

  /** Construct the sequence. */
  public A295780() {
    super(7, Directions.KING, 0, 2);
  }
}
