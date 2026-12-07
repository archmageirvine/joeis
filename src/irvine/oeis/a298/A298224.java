package irvine.oeis.a298;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A298224 Number of n X n 0..1 arrays with every element equal to 0, 1, 3, 4 or 5 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A298224 extends ArraySelector {

  /** Construct the sequence. */
  public A298224() {
    super(1, new KingNeighborTable(Directions.KING, true, 0, 1, 3, 4, 5), 1, n -> new int[] {n, n});
  }
}
