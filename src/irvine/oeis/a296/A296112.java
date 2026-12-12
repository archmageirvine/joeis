package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296112 Number of n X 5 0..1 arrays with each 1 adjacent to 3 or 4 king-move neighboring 1's.
 * @author Gregory Morse
 */
public class A296112 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296112() {
    super(5, Directions.KING, 3, 4);
  }
}
