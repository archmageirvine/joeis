package irvine.oeis.a316;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A316233 Number of nXn 0..1 arrays with every element unequal to 0, 1, 3, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A316233 extends ArraySelector {

  /** Construct the sequence. */
  public A316233() {
    super(1, new KingNeighborTable(Directions.KING, false, 0, 1, 3, 4, 5, 8), 1, n -> new int[] {n, n});
  }
}
