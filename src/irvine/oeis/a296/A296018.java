package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296018 Number of nX7 0..1 arrays with each 1 adjacent to 1 or 4 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296018 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296018() {
    super(7, Directions.KING, 1, 4);
  }
}
