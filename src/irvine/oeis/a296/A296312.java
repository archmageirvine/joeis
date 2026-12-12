package irvine.oeis.a296;

import irvine.oeis.KingNeighborArray;

/**
 * A296312 Number of nX7 0..1 arrays with each 1 adjacent to 3 or 6 king-move neighboring 1s.
 * @author Gregory Morse
 */
public class A296312 extends KingNeighborArray {

  /** Construct the sequence. */
  public A296312() {
    super(7, Directions.KING, 3, 6);
  }
}
