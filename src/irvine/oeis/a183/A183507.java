package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183507 Number of nX5 0..3 arrays with no element equal to the sum mod 4 of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A183507 extends ArraySelector {

  /** Construct the sequence. */
  public A183507() {
    super(1, new NeighborResidueArray(4, 4, NeighborResidueArray.Rule.UNEQUAL_CROSS, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
