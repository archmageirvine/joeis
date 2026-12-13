package irvine.oeis.a200;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200576
 * @author Gregory Morse
 */
public class A200576 extends ArraySelector {

  /** Construct the sequence. */
  public A200576() {
    super(1, new NeighborResidueArray(3, 3, NeighborResidueArray.Rule.UNEQUAL_CENTER_AVERAGE, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
