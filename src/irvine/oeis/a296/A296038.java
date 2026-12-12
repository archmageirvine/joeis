package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296038 Number of n X 7 0..1 arrays with each 1 adjacent to 2 or 4 king-move neighboring 1's.
 * @author Gregory Morse
 */
public class A296038 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296038() {
    super(7, Directions.KING, 2, 4);
  }
}
