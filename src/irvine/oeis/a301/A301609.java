package irvine.oeis.a301;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A301609 Number of n X n 0..1 arrays with every element equal to 1, 2 or 3 horizontally or vertically adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A301609 extends ArraySelector {

  /** Construct the sequence. */
  public A301609() {
    super(1, new KingNeighborTable(Directions.VERTICAL, true, 1, 2, 3), 1, n -> new int[] {n, n});
  }
}
