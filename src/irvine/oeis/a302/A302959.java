package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A302959 Number of n X n 0..1 arrays with every element equal to 0, 1, 2, 3 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302959 extends ArraySelector {

  /** Construct the sequence. */
  public A302959() {
    super(1, new KingNeighborTable(Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 2, 3, 6), 1, n -> new int[] {n, n});
  }
}
