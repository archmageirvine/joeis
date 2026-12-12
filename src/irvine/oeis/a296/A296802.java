package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296802 Number of n X 6 0..1 arrays with each 1 adjacent to 1, 3 or 4 king-move neighboring 1's.
 * @author Gregory Morse
 */
public class A296802 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296802() {
    super(6, Directions.KING, 1, 3, 4);
  }
}
