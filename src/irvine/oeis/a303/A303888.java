package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;

/**
 * A303888 T(n,k)=Number of nXk 0..1 arrays with every element unequal to 0, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303888 extends SparseKingNeighborTable {

  /** Construct the sequence. */
  public A303888() {
    super(Directions.KING, false, 0, 2, 3, 4);
  }
}
