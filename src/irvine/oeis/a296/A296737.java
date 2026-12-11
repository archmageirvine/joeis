package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296737 Number of nX6 0..1 arrays with each 1 adjacent to 1, 2 or 4 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296737 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296737() {
    super(6, Directions.KING, 1, 2, 4);
  }
}
