package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305763 Number of nXn 0..1 arrays with every element unequal to 0, 1, 2, 3, 4 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305763 extends ArraySelector {

  /** Construct the sequence. */
  public A305763() {
    super(1, new KingNeighborTable(Directions.KING, false, 0, 1, 2, 3, 4, 7), 1, n -> new int[] {n, n});
  }
}
