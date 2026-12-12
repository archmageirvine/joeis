package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183470
 * @author Gregory Morse
 */
public class A183470 extends ArraySelector {

  /** Construct the sequence. */
  public A183470() {
    super(1, new NeighborResidueArray(2, 2, NeighborResidueArray.Rule.EQUAL_EITHER_AXIS, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
