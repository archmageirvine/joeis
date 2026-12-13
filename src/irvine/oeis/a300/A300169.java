package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SparseKingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A300169 Number of n X n 0..1 arrays with every element equal to 2, 3, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300169 extends ArraySelector {

  /** Construct the sequence. */
  public A300169() {
    super(1, new SparseKingNeighborTable(Directions.KING, true, 2, 3, 4, 5, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
