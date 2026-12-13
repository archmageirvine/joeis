package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183480 Number of nX6 0..2 arrays with every element equal to either the sum mod 3 of its vertical neighbors or the sum mod 3 of its horizontal neighbors.
 * @author Gregory Morse
 */
public class A183480 extends ArraySelector {

  /** Construct the sequence. */
  public A183480() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.EQUAL_EITHER_AXIS, 1), 1, 1, n -> new int[] {n, 6}, true);
  }
}
