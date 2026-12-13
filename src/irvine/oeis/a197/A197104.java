package irvine.oeis.a197;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A197104 Half the number of nX3 0..3 arrays with no element equal to the average of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A197104 extends ArraySelector {

  /** Construct the sequence. */
  public A197104() {
    super(1, new NeighborResidueArray(4, 4, NeighborResidueArray.Rule.UNEQUAL_AVERAGE, 2), 1, 1, n -> new int[] {n, 3}, true);
  }
}
