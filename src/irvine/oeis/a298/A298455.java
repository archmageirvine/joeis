package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298455 Number of n X n 0..1 arrays with every element equal to 2, 3, 4, 5 or 6 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298455 extends ArraySelector {

  /** Construct the sequence. */
  public A298455() {
    super(1, new KingNeighborTable(Directions.KING, true, 2, 3, 4, 5, 6), 1, n -> new int[] {n, n});
  }
}
