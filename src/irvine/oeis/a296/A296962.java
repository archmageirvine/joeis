package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296962 Number of nX7 0..1 arrays with each 1 adjacent to 2, 3 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296962 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296962() {
    super(7, Directions.KING, 2, 3, 5);
  }
}
