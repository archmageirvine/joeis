package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A299575 Number of n X n 0..1 arrays with every element equal to 0, 3, 4, 5, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299575 extends ArraySelector {

  /** Construct the sequence. */
  public A299575() {
    super(1, new KingNeighborTable(Directions.KING, true, 0, 3, 4, 5, 7, 8), 1, n -> new int[] {n, n});
  }
}
