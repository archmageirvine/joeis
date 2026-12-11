package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296723 Number of nX6 0..1 arrays with each 1 adjacent to 0, 2 or 4 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296723 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296723() {
    super(6, Directions.KING, 0, 2, 4);
  }
}
