package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A304849
 * @author Gregory Morse
 */
public class A304849 extends ArraySelector {

  /** Construct the sequence. */
  public A304849() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 1, 3, 4, 7), 1, n -> new int[] {n, n});
  }
}
