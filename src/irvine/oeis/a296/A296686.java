package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296686 Number of nX6 0..1 arrays with each 1 adjacent to 1, 2 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296686 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296686() {
    super(6, Directions.KING, 1, 2, 3);
  }
}
