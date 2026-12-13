package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A305047
 * @author Gregory Morse
 */
public class A305047 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A305047() {
    super(Directions.KING, false, 0, 2, 3, 6, 7);
  }
}
