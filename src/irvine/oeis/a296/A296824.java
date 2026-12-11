package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296824 Number of n X 5 0..1 arrays with each 1 adjacent to 2, 3 or 4 king-move neighboring 1's.
 * @author Gregory Morse
 */
public class A296824 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296824() {
    super(5, Directions.KING, 2, 3, 4);
  }
}
