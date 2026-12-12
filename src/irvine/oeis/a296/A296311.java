package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296311 Number of nX6 0..1 arrays with each 1 adjacent to 3 or 6 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296311 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296311() {
    super(6, Directions.KING, 3, 6);
  }
}
