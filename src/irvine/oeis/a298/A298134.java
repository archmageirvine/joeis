package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298134 Number of n X n 0..1 arrays with every element equal to 2, 3, 5 or 7 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298134 extends ArraySelector {

  /** Construct the sequence. */
  public A298134() {
    super(1, new KingNeighborTable(Directions.KING, true, 2, 3, 5, 7), 1, n -> new int[] {n, n});
  }
}
