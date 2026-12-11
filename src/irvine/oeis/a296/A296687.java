package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296687 Number of nX7 0..1 arrays with each 1 adjacent to 1, 2 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296687 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296687() {
    super(7, Directions.KING, 1, 2, 3);
  }
}
