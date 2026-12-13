package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A304848 T(n,k) = Number of n X k 0..1 arrays with every element unequal to 0, 1, 2, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304848 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A304848() {
    super(Directions.KING, false, 0, 1, 2, 4, 7);
  }
}
