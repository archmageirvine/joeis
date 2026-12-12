package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296017 Number of nX6 0..1 arrays with each 1 adjacent to 1 or 4 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296017 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296017() {
    super(6, Directions.KING, 1, 4);
  }
}
