package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A306172 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306172 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A306172() {
    super(Directions.KING, false, 0, 1, 3, 5, 6, 7);
  }
}
