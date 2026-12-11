package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296673 Number of nX7 0..1 arrays with each 1 adjacent to 0, 2 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296673 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296673() {
    super(7, Directions.KING, 0, 2, 3);
  }
}
