package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A299175
 * @author Gregory Morse
 */
public class A299175 extends ArraySelector {

  /** Construct the sequence. */
  public A299175() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 0, 1, 2, 3, 6, 7), 1, n -> new int[] {n, n});
  }
}
