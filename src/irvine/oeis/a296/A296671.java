package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296671 Number of nX5 0..1 arrays with each 1 adjacent to 0, 2 or 3 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296671 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296671() {
    super(5, Directions.KING, 0, 2, 3);
  }
}
