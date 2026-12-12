package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296736 Number of n X 5 0..1 arrays with each 1 adjacent to 1, 2 or 4 king-move neighboring 1's.
 * @author Gregory Morse
 */
public class A296736 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296736() {
    super(5, Directions.KING, 1, 2, 4);
  }
}
