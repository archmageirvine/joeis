package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298764 Number of n X n 0..1 arrays with every element equal to 1, 2, 3, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298764 extends ArraySelector {

  /** Construct the sequence. */
  public A298764() {
    super(1, new KingNeighborTable(Directions.KING, true, 1, 2, 3, 5, 8), 1, n -> new int[] {n, n});
  }
}
