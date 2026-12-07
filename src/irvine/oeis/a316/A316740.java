package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A316740 T(n,k) = Number of n X k 0..1 arrays with every element unequal to 1, 2, 3, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316740 extends KingNeighborTable {

  /** Construct the sequence. */
  public A316740() {
    super(Directions.KING, false, 1, 2, 3, 6, 7, 8);
  }
}
