package irvine.oeis.a306;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A306166 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 2, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A306166 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A306166() {
    super(Directions.KING, false, 0, 1, 2, 5, 6, 7);
  }
}
