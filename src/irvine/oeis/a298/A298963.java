package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A298963
 * @author Gregory Morse
 */
public class A298963 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A298963() {
    super(Directions.KING, true, 3, 5, 6, 7, 8);
  }
}
