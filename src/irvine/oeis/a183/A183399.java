package irvine.oeis.a183;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183399 Half the number of n X 3 binary arrays with no element equal to a strict majority of its diagonal and antidiagonal neighbors.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A183399 extends ArraySelector {

  /** Construct the sequence. */
  public A183399() {
    super(1, new ColorOrbitNeighborArray(2, Directions.BOTH_DIAGONALS, true, 0), 1, n -> new int[] {n, 3});
  }
}
