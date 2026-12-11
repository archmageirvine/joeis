package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296833 Number of nX7 0..1 arrays with each 1 adjacent to 0, 3 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296833 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296833() {
    super(7, Directions.KING, 0, 3, 5);
  }
}
