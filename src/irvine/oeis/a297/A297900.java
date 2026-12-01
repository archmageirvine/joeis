package irvine.oeis.a297;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A297900 Number of n X n 0..1 arrays with every element equal to 0, 1, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A297900 extends ArraySelector {

  /** Construct the sequence. */
  public A297900() {
    super(1, new KingNeighborTable(Directions.KING, true, 0, 1, 3, 4), 1, n -> new int[] {n, n});
  }
}
