package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183520 Number of n X 3 0..2 arrays with each element equal to either the sum mod 3 of its horizontal and vertical neighbors or the sum mod 3 of its diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A183520 extends ArraySelector {

  /** Construct the sequence. */
  public A183520() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.EQUAL_CROSS_OR_DIAGONAL, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
