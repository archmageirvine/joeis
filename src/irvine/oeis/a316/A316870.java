package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A316870 Number of nXn 0..1 arrays with every element unequal to 0, 1, 2, 3, 5, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316870 extends ArraySelector {

  /** Construct the sequence. */
  public A316870() {
    super(1, new KingNeighborTable(Directions.KING, false, 0, 1, 2, 3, 5, 6, 7), 1, n -> new int[] {n, n});
  }
}
