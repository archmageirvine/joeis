package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A316283 Number of n X n 0..1 arrays with every element unequal to 0, 1, 2, 3, 6 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316283 extends ArraySelector {

  /** Construct the sequence. */
  public A316283() {
    super(1, new KingNeighborTable(Directions.KING, false, 0, 1, 2, 3, 6, 8), 1, n -> new int[] {n, n});
  }
}
