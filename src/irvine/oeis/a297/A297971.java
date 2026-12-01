package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A297971 Number of n X n 0..1 arrays with every element equal to 2, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297971 extends ArraySelector {

  /** Construct the sequence. */
  public A297971() {
    super(1, new KingNeighborTable(Directions.KING, true, 2, 3, 4, 5), 1, n -> new int[] {n, n});
  }
}
