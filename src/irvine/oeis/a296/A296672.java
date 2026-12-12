package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296672 Number of nX6 0..1 arrays with each 1 adjacent to 0, 2 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296672 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296672() {
    super(6, Directions.KING, 0, 2, 3);
  }
}
