package irvine.oeis.a183;

import irvine.oeis.NeighborResidueArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183375
 * @author Gregory Morse
 */
public class A183375 extends ArraySelector {

  /** Construct the sequence. */
  public A183375() {
    super(1, new NeighborResidueArray(2, 3, NeighborResidueArray.Rule.UNEQUAL_KING, 1), 1, 1, n -> new int[] {n, n}, true);
  }
}
