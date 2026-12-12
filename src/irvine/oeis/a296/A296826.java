package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296826 Number of nX7 0..1 arrays with each 1 adjacent to 2, 3 or 4 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296826 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296826() {
    super(7, Directions.KING, 2, 3, 4);
  }
}
