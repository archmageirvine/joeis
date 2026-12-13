package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A304842 Number of n X n 0..1 arrays with every element unequal to 0, 1, 2, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304842 extends ArraySelector {

  /** Construct the sequence. */
  public A304842() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 1, 2, 4, 7), 1, n -> new int[] {n, n});
  }
}
