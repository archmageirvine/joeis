package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A304663 Number of n X n 0..1 arrays with every element unequal to 0, 1, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304663 extends ArraySelector {

  /** Construct the sequence. */
  public A304663() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 1, 3, 5, 6), 1, n -> new int[] {n, n});
  }
}
