package irvine.oeis.a200;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200574 Number of nX3 0..2 arrays with no average of any element and its horizontal and vertical neighbors equal to one.
 * @author Gregory Morse
 */
public class A200574 extends ArraySelector {

  /** Construct the sequence. */
  public A200574() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.UNEQUAL_CENTER_AVERAGE, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
