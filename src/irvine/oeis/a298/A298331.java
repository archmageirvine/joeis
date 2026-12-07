package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298331 Number of n X n 0..1 arrays with every element equal to 1, 2, 3, 4 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298331 extends ArraySelector {

  /** Construct the sequence. */
  public A298331() {
    super(1, new KingNeighborTable(Directions.KING, true, 1, 2, 3, 4, 6), 1, n -> new int[] {n, n});
  }
}
