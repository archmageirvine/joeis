package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A304003
 * @author Gregory Morse
 */
public class A304003 extends ArraySelector {

  /** Construct the sequence. */
  public A304003() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 2, 3, 5), 1, n -> new int[] {n, n});
  }
}
