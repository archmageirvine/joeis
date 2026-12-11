package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296156 Number of n X 7 0..1 arrays with each 1 adjacent to 3 or 5 king-move neighboring 1's.
 * @author Gregory Morse
 */
public class A296156 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296156() {
    super(7, Directions.KING, 3, 5);
  }
}
