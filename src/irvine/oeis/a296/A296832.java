package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296832 Number of nX6 0..1 arrays with each 1 adjacent to 0, 3 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296832 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296832() {
    super(6, Directions.KING, 0, 3, 5);
  }
}
