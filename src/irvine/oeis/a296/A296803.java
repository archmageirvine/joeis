package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296803 Number of nX7 0..1 arrays with each 1 adjacent to 1, 3 or 4 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296803 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296803() {
    super(7, Directions.KING, 1, 3, 4);
  }
}
