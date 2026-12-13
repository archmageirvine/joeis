package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A306166
 * @author Gregory Morse
 */
public class A306166 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A306166() {
    super(Directions.KING, false, 0, 1, 2, 5, 6, 7);
  }
}
