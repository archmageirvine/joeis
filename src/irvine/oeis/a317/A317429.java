package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A317429 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 1, 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317429 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A317429() {
    super(Directions.KING, false, 0, 1, 3, 5, 6, 7, 8);
  }
}
