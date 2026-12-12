package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A306172
 * @author Gregory Morse
 */
public class A306172 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A306172() {
    super(Directions.KING, false, 0, 1, 3, 5, 6, 7);
  }
}
