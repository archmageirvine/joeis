package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A316427
 * @author Gregory Morse
 */
public class A316427 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A316427() {
    super(Directions.KING, false, 0, 1, 3, 5, 6, 8);
  }
}
