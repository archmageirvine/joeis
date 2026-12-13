package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183488 Number of nX5 0..3 arrays with every element equal to either the sum mod 4 of its vertical neighbors or the sum mod 4 of its horizontal neighbors.
 * @author Gregory Morse
 */
public class A183488 extends ArraySelector {

  /** Construct the sequence. */
  public A183488() {
    super(1, new NeighborResidueArray(4, 4, NeighborResidueArray.Rule.EQUAL_EITHER_AXIS, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
