package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A299445
 * @author Gregory Morse
 */
public class A299445 extends ArraySelector {

  /** Construct the sequence. */
  public A299445() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 0, 1, 3, 5, 6, 8), 1, n -> new int[] {n, n});
  }
}
