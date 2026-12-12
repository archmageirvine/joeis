package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A303881
 * @author Gregory Morse
 */
public class A303881 extends ArraySelector {

  /** Construct the sequence. */
  public A303881() {
    super(1, new SparseKingNeighborTable(Directions.KING, false, 0, 2, 3, 4), 1, n -> new int[] {n, n});
  }
}
