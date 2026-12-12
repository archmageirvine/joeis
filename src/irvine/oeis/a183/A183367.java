package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183367
 * @author Gregory Morse
 */
public class A183367 extends ArraySelector {

  /** Construct the sequence. */
  public A183367() {
    super(1, new NeighborResidueArray(2, 3, NeighborResidueArray.Rule.UNEQUAL_CROSS, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
