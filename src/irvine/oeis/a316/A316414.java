package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A316414
 * @author Gregory Morse
 */
public class A316414 extends ArraySelector {

  /** Construct the sequence. */
  public A316414() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 1, 2, 5, 6, 8), 1, n -> new int[] {n, n});
  }
}
