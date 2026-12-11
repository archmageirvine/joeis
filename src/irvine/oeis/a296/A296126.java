package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296126 Number of nX6 0..1 arrays with each 1 adjacent to 2 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296126 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296126() {
    super(6, Directions.KING, 2, 5);
  }
}
