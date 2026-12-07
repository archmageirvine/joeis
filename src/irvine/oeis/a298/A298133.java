package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A298133 T(n,k) is the number of n X k 0..1 arrays with every element equal to 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298133 extends KingNeighborTable {

  /** Construct the sequence. */
  public A298133() {
    super(Directions.KING, true, 2, 3, 4, 7);
  }
}
