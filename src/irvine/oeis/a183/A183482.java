package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183482
 * @author Gregory Morse
 */
public class A183482 extends ArraySelector {

  /** Construct the sequence. */
  public A183482() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.EQUAL_EITHER_AXIS, 1), 1, 1, n -> new int[] {n, 8}, true);
  }
}
