package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296685 Number of nX5 0..1 arrays with each 1 adjacent to 1, 2 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296685 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296685() {
    super(5, Directions.KING, 1, 2, 3);
  }
}
