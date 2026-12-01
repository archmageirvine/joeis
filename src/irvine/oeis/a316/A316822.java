package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;

/**
 * A316822 T(n,k) = Number of n X k 0..1 arrays with every element unequal to 0, 1, 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316822 extends KingNeighborTable {

  /** Construct the sequence. */
  public A316822() {
    super(Directions.KING, false, 0, 1, 2, 3, 4, 6, 7);
  }
}
