package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305083 Number of n X n 0..1 arrays with every element unequal to 1, 2, 3, 6 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305083 extends ArraySelector {

  /** Construct the sequence. */
  public A305083() {
    super(1, new KingNeighborTable(Directions.KING, false, 1, 2, 3, 6, 7), 1, n -> new int[] {n, n});
  }
}
