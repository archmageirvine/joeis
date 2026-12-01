package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305587 Number of n X n 0..1 arrays with every element unequal to 0, 1, 2, 3, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305587 extends ArraySelector {

  /** Construct the sequence. */
  public A305587() {
    super(1, new KingNeighborTable(Directions.KING, false, 0, 1, 2, 3, 5, 6), 1, n -> new int[] {n, n});
  }
}
