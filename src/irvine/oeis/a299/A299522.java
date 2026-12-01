package irvine.oeis.a299;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A299522 Number of n X n 0..1 arrays with every element equal to 1, 3, 4, 5, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A299522 extends ArraySelector {

  /** Construct the sequence. */
  public A299522() {
    super(1, new KingNeighborTable(Directions.KING, true, 1, 3, 4, 5, 6, 8), 1, n -> new int[] {n, n});
  }
}
