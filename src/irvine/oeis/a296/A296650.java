package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296650 Number of n X 7 0..1 arrays with each 1 adjacent to 0, 1 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296650 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296650() {
    super(7, Directions.KING, 0, 1, 3);
  }
}
