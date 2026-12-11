package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297017 Number of nX5 0..1 arrays with each 1 adjacent to 3, 4 or 6 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A297017 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297017() {
    super(5, Directions.KING, 3, 4, 6);
  }
}
