package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296987 Number of nX5 0..1 arrays with each 1 adjacent to 3, 4 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296987 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296987() {
    super(5, Directions.KING, 3, 4, 5);
  }
}
