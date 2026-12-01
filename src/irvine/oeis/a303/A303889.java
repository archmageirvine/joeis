package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A303889 Number of n X n 0..1 arrays with every element unequal to 1, 2, 3 or 4 king-move adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303889 extends ArraySelector {

  /** Construct the sequence. */
  public A303889() {
    super(1, new KingNeighborTable(Directions.KING, false, 1, 2, 3, 4), 1, n -> new int[] {n, n});
  }
}
