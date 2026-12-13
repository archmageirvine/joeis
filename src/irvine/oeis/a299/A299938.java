package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A299938
 * @author Gregory Morse
 */
public class A299938 extends ArraySelector {

  /** Construct the sequence. */
  public A299938() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 0, 1, 2, 3, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
