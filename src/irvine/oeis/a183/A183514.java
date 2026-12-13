package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183514 Number of nX6 binary arrays with each element equal to either the sum mod 2 of its horizontal and vertical neighbors or the sum mod 2 of its diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A183514 extends ArraySelector {

  /** Construct the sequence. */
  public A183514() {
    super(1, new NeighborResidueArray(2, 2, NeighborResidueArray.Rule.EQUAL_CROSS_OR_DIAGONAL, 1), 1, 1, n -> new int[] {n, 6}, true);
  }
}
