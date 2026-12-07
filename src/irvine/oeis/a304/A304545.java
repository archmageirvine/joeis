package irvine.oeis.a304;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A304545 Number of n X n 0..1 arrays with every element unequal to 0, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A304545 extends ArraySelector {

  /** Construct the sequence. */
  public A304545() {
    super(1, new KingNeighborTable(Directions.KING, false, 0, 2, 3, 4, 6), 1, n -> new int[] {n, n});
  }
}
