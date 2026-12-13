package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A316731
 * @author Gregory Morse
 */
public class A316731 extends ArraySelector {

  /** Construct the sequence. */
  public A316731() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 2, 3, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
