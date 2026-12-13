package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A304842
 * @author Gregory Morse
 */
public class A304842 extends ArraySelector {

  /** Construct the sequence. */
  public A304842() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 1, 2, 4, 7), 1, n -> new int[] {n, n});
  }
}
