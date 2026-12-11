package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296738 Number of n X 7 0..1 arrays with each 1 adjacent to 1, 2 or 4 king-move neighboring 1's.
 * @author Gregory Morse
 */
public class A296738 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296738() {
    super(7, Directions.KING, 1, 2, 4);
  }
}
