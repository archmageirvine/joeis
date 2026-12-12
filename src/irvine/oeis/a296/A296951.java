package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296951 Number of nX7 0..1 arrays with each 1 adjacent to 1, 3 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296951 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296951() {
    super(7, Directions.KING, 1, 3, 5);
  }
}
