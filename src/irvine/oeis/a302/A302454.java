package irvine.oeis.a302;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A302454 Number of n X n 0..1 arrays with every element equal to 0, 2, 3 or 5 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A302454 extends ArraySelector {

  /** Construct the sequence. */
  public A302454() {
    super(1, new KingNeighborTable(Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 2, 3, 5), 1, n -> new int[] {n, n});
  }
}
