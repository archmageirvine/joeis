package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183379
 * @author Gregory Morse
 */
public class A183379 extends ArraySelector {

  /** Construct the sequence. */
  public A183379() {
    super(1, new NeighborResidueArray(2, 3, NeighborResidueArray.Rule.UNEQUAL_KING, 1), 1, 1, n -> new int[] {n, 6}, true);
  }
}
