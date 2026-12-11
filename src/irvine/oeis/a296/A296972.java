package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296972 Number of nX6 0..1 arrays with each 1 adjacent to 2, 4 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296972 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296972() {
    super(6, Directions.KING, 2, 4, 5);
  }
}
