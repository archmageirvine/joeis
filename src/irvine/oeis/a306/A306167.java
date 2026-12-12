package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A306167
 * @author Gregory Morse
 */
public class A306167 extends ArraySelector {

  /** Construct the sequence. */
  public A306167() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 1, 3, 5, 6, 7), 1, n -> new int[] {n, n});
  }
}
