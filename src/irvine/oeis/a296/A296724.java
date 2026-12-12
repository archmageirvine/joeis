package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296724 Number of nX7 0..1 arrays with each 1 adjacent to 0, 2 or 4 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296724 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296724() {
    super(7, Directions.KING, 0, 2, 4);
  }
}
