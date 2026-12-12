package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296949 Number of nX5 0..1 arrays with each 1 adjacent to 1, 3 or 5 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296949 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296949() {
    super(5, Directions.KING, 1, 3, 5);
  }
}
