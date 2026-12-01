package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A299215 Number of n X n 0..1 arrays with every element equal to 0, 2, 3, 4, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299215 extends ArraySelector {

  /** Construct the sequence. */
  public A299215() {
    super(1, new KingNeighborTable(Directions.KING, true, 0, 2, 3, 4, 6, 7), 1, n -> new int[] {n, n});
  }
}
