package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A304901 T(n,k) = Number of n X k 0..1 arrays with every element unequal to 1, 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304901 extends KingNeighborTable {

  /** Construct the sequence. */
  public A304901() {
    super(Directions.KING, false, 1, 2, 3, 4, 7);
  }
}
