package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298568
 * @author Gregory Morse
 */
public class A298568 extends ArraySelector {

  /** Construct the sequence. */
  public A298568() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 0, 2, 4, 5, 7), 1, n -> new int[] {n, n});
  }
}
