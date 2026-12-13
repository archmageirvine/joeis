package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A306160
 * @author Gregory Morse
 */
public class A306160 extends ArraySelector {

  /** Construct the sequence. */
  public A306160() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 1, 2, 5, 6, 7), 1, n -> new int[] {n, n});
  }
}
