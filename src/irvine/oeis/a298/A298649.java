package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298649
 * @author Gregory Morse
 */
public class A298649 extends ArraySelector {

  /** Construct the sequence. */
  public A298649() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 1, 2, 3, 6, 7), 1, n -> new int[] {n, n});
  }
}
