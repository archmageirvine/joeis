package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296649 Number of nX6 0..1 arrays with each 1 adjacent to 0, 1 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296649 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296649() {
    super(6, Directions.KING, 0, 1, 3);
  }
}
