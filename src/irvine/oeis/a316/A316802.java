package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A316802
 * @author Gregory Morse
 */
public class A316802 extends ArraySelector {

  /** Construct the sequence. */
  public A316802() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 1, 2, 3, 4, 5, 6), 1, n -> new int[] {n, n});
  }
}
