package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray;

/**
 * A297072 Number of nX7 0..1 arrays with no 1 adjacent to 1 king-move neighboring 1.
 * @author Gregory Morse
 */
public class A297072 extends KingNeighborArray {

  /** Construct the sequence. */
  public A297072() {
    super(7, Directions.KING, 0, 2, 3, 4, 5, 6, 7, 8);
  }
}
