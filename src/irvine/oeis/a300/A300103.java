package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A300103 Number of n X n 0..1 arrays with every element equal to 1, 2, 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300103 extends ArraySelector {

  /** Construct the sequence. */
  public A300103() {
    super(1, new KingNeighborTable(Directions.KING, true, 1, 2, 3, 5, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
