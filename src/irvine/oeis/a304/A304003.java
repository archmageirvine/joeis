package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A304003 Number of n X n 0..1 arrays with every element unequal to 0, 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304003 extends ArraySelector {

  /** Construct the sequence. */
  public A304003() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 2, 3, 5), 1, n -> new int[] {n, n});
  }
}
