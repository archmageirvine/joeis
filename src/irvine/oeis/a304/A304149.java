package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A304149 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 1, 2, 3 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304149 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A304149() {
    super(Directions.KING, false, 1, 2, 3, 6);
  }
}
