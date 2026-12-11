package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296950 Number of nX6 0..1 arrays with each 1 adjacent to 1, 3 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296950 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296950() {
    super(6, Directions.KING, 1, 3, 5);
  }
}
