package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183366
 * @author Gregory Morse
 */
public class A183366 extends ArraySelector {

  /** Construct the sequence. */
  public A183366() {
    super(1, new NeighborResidueArray(2, 3, NeighborResidueArray.Rule.UNEQUAL_CROSS, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
