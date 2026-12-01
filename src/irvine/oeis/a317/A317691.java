package irvine.oeis.a317;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A317691 Number of nXn 0..1 arrays with every element unequal to 0, 1, 3, 4, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A317691 extends ArraySelector {

  /** Construct the sequence. */
  public A317691() {
    super(1, new KingNeighborTable(Directions.KING, false, 0, 1, 3, 4, 5, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
