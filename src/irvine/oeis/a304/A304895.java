package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A304895 Number of n X n 0..1 arrays with every element unequal to 1, 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304895 extends ArraySelector {

  /** Construct the sequence. */
  public A304895() {
    super(1, new KingNeighborTable(Directions.KING, false, 1, 2, 3, 4, 7), 1, n -> new int[] {n, n});
  }
}
