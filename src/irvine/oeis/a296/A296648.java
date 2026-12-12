package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296648 Number of nX5 0..1 arrays with each 1 adjacent to 0, 1 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296648 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296648() {
    super(5, Directions.KING, 0, 1, 3);
  }
}
