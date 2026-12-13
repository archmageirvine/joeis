package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298958 Number of n X n 0..1 arrays with every element equal to 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298958 extends ArraySelector {

  /** Construct the sequence. */
  public A298958() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 3, 5, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
