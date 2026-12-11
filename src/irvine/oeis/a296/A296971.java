package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296971 Number of nX5 0..1 arrays with each 1 adjacent to 2, 4 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296971 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296971() {
    super(5, Directions.KING, 2, 4, 5);
  }
}
