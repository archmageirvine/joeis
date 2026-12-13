package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183486
 * @author Gregory Morse
 */
public class A183486 extends ArraySelector {

  /** Construct the sequence. */
  public A183486() {
    super(1, new NeighborResidueArray(4, 4, NeighborResidueArray.Rule.EQUAL_EITHER_AXIS, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
