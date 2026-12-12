package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296960 Number of nX5 0..1 arrays with each 1 adjacent to 2, 3 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296960 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296960() {
    super(5, Directions.KING, 2, 3, 5);
  }
}
