package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A299603
 * @author Gregory Morse
 */
public class A299603 extends ArraySelector {

  /** Construct the sequence. */
  public A299603() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 1, 2, 3, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
