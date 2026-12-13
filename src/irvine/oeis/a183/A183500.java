package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183500 Half the number of nX8 0..2 arrays with no element equal to the sum mod 3 of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A183500 extends ArraySelector {

  /** Construct the sequence. */
  public A183500() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.UNEQUAL_CROSS, 2), 1, 1, n -> new int[] {n, 8}, true);
  }
}
