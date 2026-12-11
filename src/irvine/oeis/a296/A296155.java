package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296155 Number of n X 6 0..1 arrays with each 1 adjacent to 3 or 5 king-move neighboring 1's.
 * @author Gregory Morse
 */
public class A296155 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296155() {
    super(6, Directions.KING, 3, 5);
  }
}
