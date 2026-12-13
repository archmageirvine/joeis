package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183478 Number of nX4 0..2 arrays with every element equal to either the sum mod 3 of its vertical neighbors or the sum mod 3 of its horizontal neighbors.
 * @author Gregory Morse
 */
public class A183478 extends ArraySelector {

  /** Construct the sequence. */
  public A183478() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.EQUAL_EITHER_AXIS, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
