package irvine.oeis.a197;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A197105
 * @author Gregory Morse
 */
public class A197105 extends ArraySelector {

  /** Construct the sequence. */
  public A197105() {
    super(1, new NeighborResidueArray(4, 4, NeighborResidueArray.Rule.UNEQUAL_AVERAGE, 2), 1, 1, n -> new int[] {n, 4}, true);
  }
}
