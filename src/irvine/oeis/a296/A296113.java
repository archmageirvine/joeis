package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296113 Number of nX6 0..1 arrays with each 1 adjacent to 3 or 4 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296113 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296113() {
    super(6, Directions.KING, 3, 4);
  }
}
