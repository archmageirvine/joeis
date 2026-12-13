package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A300202 Number of n X n 0..1 arrays with every element equal to 0, 1, 2, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300202 extends ArraySelector {

  /** Construct the sequence. */
  public A300202() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 0, 1, 2, 3, 4, 5, 6, 8), 1, n -> new int[] {n, n});
  }
}
