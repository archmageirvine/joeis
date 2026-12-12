package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298958
 * @author Gregory Morse
 */
public class A298958 extends ArraySelector {

  /** Construct the sequence. */
  public A298958() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 3, 5, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
