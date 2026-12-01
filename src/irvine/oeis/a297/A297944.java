package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A297944 Number of n X n 0..1 arrays with every element equal to 1, 2, 3 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297944 extends ArraySelector {

  /** Construct the sequence. */
  public A297944() {
    super(1, new KingNeighborTable(Directions.KING, true, 1, 2, 3, 5), 1, n -> new int[] {n, n});
  }
}
