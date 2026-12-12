package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A304142
 * @author Gregory Morse
 */
public class A304142 extends ArraySelector {

  /** Construct the sequence. */
  public A304142() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 1, 2, 3, 6), 1, n -> new int[] {n, n});
  }
}
