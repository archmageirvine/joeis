package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A303034 Number of n X n 0..1 arrays with every element equal to 0, 1, 3, 4 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303034 extends ArraySelector {

  /** Construct the sequence. */
  public A303034() {
    super(1, new KingNeighborTable(Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 1, 3, 4, 6), 1, n -> new int[] {n, n});
  }
}
