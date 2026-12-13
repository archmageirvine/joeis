package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A303888
 * @author Gregory Morse
 */
public class A303888 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A303888() {
    super(Directions.KING, false, 0, 2, 3, 4);
  }
}
