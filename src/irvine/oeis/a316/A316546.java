package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A316546
 * @author Gregory Morse
 */
public class A316546 extends ArraySelector {

  /** Construct the sequence. */
  public A316546() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 1, 3, 4, 7, 8), 1, n -> new int[] {n, n});
  }
}
