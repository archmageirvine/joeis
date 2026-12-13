package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A299833
 * @author Gregory Morse
 */
public class A299833 extends ArraySelector {

  /** Construct the sequence. */
  public A299833() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 1, 2, 3, 4, 5, 6, 8), 1, n -> new int[] {n, n});
  }
}
