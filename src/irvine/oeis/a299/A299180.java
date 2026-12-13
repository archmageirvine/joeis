package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A299180
 * @author Gregory Morse
 */
public class A299180 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A299180() {
    super(Directions.KING, true, 0, 1, 2, 3, 6, 7);
  }
}
