package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298661 Number of n X n 0..1 arrays with every element equal to 0, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298661 extends ArraySelector {

  /** Construct the sequence. */
  public A298661() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 0, 3, 4, 6, 7), 1, n -> new int[] {n, n});
  }
}
