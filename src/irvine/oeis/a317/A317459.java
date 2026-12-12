package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A317459
 * @author Gregory Morse
 */
public class A317459 extends ArraySelector {

  /** Construct the sequence. */
  public A317459() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 2, 3, 4, 5, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
