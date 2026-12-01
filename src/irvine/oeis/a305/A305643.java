package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305643 Number of nXn 0..1 arrays with every element unequal to 0, 1, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305643 extends ArraySelector {

  /** Construct the sequence. */
  public A305643() {
    super(1, new KingNeighborTable(Directions.KING, false, 0, 1, 3, 4, 5, 6), 1, n -> new int[] {n, n});
  }
}
