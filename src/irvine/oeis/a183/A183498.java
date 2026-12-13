package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183498
 * @author Gregory Morse
 */
public class A183498 extends ArraySelector {

  /** Construct the sequence. */
  public A183498() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.UNEQUAL_CROSS, 2), 1, 1, n -> new int[] {n, 5}, true);
  }
}
