package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298721 Number of n X n 0..1 arrays with every element equal to 0, 2, 3, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298721 extends ArraySelector {

  /** Construct the sequence. */
  public A298721() {
    super(1, new KingNeighborTable(Directions.KING, true, 0, 2, 3, 5, 8), 1, n -> new int[] {n, n});
  }
}
