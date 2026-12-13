package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A299061 Number of n X n 0..1 arrays with every element equal to 1, 2, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299061 extends ArraySelector {

  /** Construct the sequence. */
  public A299061() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 1, 2, 3, 4, 5, 6), 1, n -> new int[] {n, n});
  }
}
