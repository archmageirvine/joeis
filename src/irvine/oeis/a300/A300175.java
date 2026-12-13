package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A300175 T(n,k)=Number of nXk 0..1 arrays with every element equal to 2, 3, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300175 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A300175() {
    super(Directions.KING, true, 2, 3, 4, 5, 6, 7, 8);
  }
}
