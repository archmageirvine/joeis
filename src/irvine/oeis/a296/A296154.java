package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296154 Number of nX5 0..1 arrays with each 1 adjacent to 3 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296154 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296154() {
    super(5, Directions.KING, 3, 5);
  }
}
