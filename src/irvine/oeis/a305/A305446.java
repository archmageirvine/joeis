package irvine.oeis.a305;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A305446 Number of nXn 0..1 arrays with every element unequal to 1, 2, 4, 5 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A305446 extends ArraySelector {

  /** Construct the sequence. */
  public A305446() {
    super(1, new KingNeighborTable(Directions.KING, false, 1, 2, 4, 5, 8), 1, n -> new int[] {n, n});
  }
}
