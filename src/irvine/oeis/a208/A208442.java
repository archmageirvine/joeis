package irvine.oeis.a208;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208442 Number of n X 5 0..2 arrays with no element equal the average of immediate neighbors vertically above and horizontally left of it.
 * @author Gregory Morse
 */
public class A208442 extends ArraySelector {

  /** Construct the sequence. */
  public A208442() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.UNEQUAL_NW_AVERAGE, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
