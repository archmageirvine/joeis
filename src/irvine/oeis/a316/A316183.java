package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A316183
 * @author Gregory Morse
 */
public class A316183 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A316183() {
    super(Directions.KING, false, 0, 1, 2, 3, 4, 8);
  }
}
