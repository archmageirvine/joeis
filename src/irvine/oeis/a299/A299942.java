package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A299942
 * @author Gregory Morse
 */
public class A299942 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A299942() {
    super(Directions.KING, true, 0, 1, 2, 3, 6, 7, 8);
  }
}
