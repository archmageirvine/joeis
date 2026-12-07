package irvine.oeis.a300;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A300083 Number of n X n 0..1 arrays with every element equal to 0, 1, 3, 5, 6, 7 or 8 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A300083 extends ArraySelector {

  /** Construct the sequence. */
  public A300083() {
    super(1, new KingNeighborTable(Directions.KING, true, 0, 1, 3, 5, 6, 7, 8), 1, n -> new int[] {n, n});
  }
}
