package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A316518
 * @author Gregory Morse
 */
public class A316518 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A316518() {
    super(Directions.KING, false, 0, 1, 2, 3, 7, 8);
  }
}
