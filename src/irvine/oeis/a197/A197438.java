package irvine.oeis.a197;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A197438 Number of nX4 0..2 arrays with no element equal to the average of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A197438 extends ArraySelector {

  /** Construct the sequence. */
  public A197438() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.UNEQUAL_AVERAGE, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
