package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183502 Number of n X n 0..3 arrays with no element equal to the sum mod 4 of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A183502 extends ArraySelector {

  /** Construct the sequence. */
  public A183502() {
    super(1, new NeighborResidueArray(4, 4, NeighborResidueArray.Rule.UNEQUAL_CROSS, 1), 1, 1, n -> new int[] {n, n}, true);
  }
}
