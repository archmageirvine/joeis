package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A303881 Number of n X n 0..1 arrays with every element unequal to 0, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303881 extends ArraySelector {

  /** Construct the sequence. */
  public A303881() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 2, 3, 4), 1, n -> new int[] {n, n});
  }
}
