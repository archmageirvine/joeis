package irvine.oeis.a303;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.KingNeighborTable;
import irvine.oeis.triangle.ArraySelector;

/**
 * A303618 Number of n X n 0..1 arrays with every element equal to 0, 2, 3, 4, 5 or 6 horizontally, diagonally or antidiagonally adjacent elements, with upper left element zero.
 * @author Gregory Morse
 */
public class A303618 extends ArraySelector {

  /** Construct the sequence. */
  public A303618() {
    super(1, new KingNeighborTable(Directions.DIAGONAL_ANTIDIAGONAL, true, 0, 2, 3, 4, 5, 6), 1, n -> new int[] {n, n});
  }
}
