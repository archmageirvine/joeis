package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183472 Number of nX7 binary arrays with every element equal to either the sum mod 2 of its vertical neighbors or the sum mod 2 of its horizontal neighbors.
 * @author Gregory Morse
 */
public class A183472 extends ArraySelector {

  /** Construct the sequence. */
  public A183472() {
    super(1, new NeighborResidueArray(2, 2, NeighborResidueArray.Rule.EQUAL_EITHER_AXIS, 1), 1, 1, n -> new int[] {n, 7}, true);
  }
}
