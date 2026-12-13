package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A300175
 * @author Gregory Morse
 */
public class A300175 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A300175() {
    super(Directions.KING, true, 2, 3, 4, 5, 6, 7, 8);
  }
}
