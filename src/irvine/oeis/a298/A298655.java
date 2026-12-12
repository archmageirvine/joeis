package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298655
 * @author Gregory Morse
 */
public class A298655 extends ArraySelector {

  /** Construct the sequence. */
  public A298655() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 1, 2, 4, 6, 7), 1, n -> new int[] {n, n});
  }
}
