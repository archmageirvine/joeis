package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A305182
 * @author Gregory Morse
 */
public class A305182 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A305182() {
    super(Directions.KING, false, 1, 2, 5, 6, 7);
  }
}
