package irvine.oeis.a209;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209043
 * @author Gregory Morse
 */
public class A209043 extends ArraySelector {

  /** Construct the sequence. */
  public A209043() {
    super(1, new NeighborResidueArray(4, 4, NeighborResidueArray.Rule.UNEQUAL_NW_AVERAGE, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
