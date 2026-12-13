package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298568 Number of n X n 0..1 arrays with every element equal to 0, 2, 4, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298568 extends ArraySelector {

  /** Construct the sequence. */
  public A298568() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 0, 2, 4, 5, 7), 1, n -> new int[] {n, n});
  }
}
