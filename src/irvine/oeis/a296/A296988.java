package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296988 Number of nX6 0..1 arrays with each 1 adjacent to 3, 4 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296988 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296988() {
    super(6, Directions.KING, 3, 4, 5);
  }
}
